package com.gman;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class Main {
	public static void main(String[] args) {
		if (args.length == 0) {
			System.out.println("Please provide the input file path as an argument");
			return;
		}

		String filePath = args[0];
		File file = new File(filePath);

		if (!file.exists()) {
			System.out.println("File not found at " + filePath);
			return;
		}

		try (BufferedReader br = new BufferedReader(
				new InputStreamReader(new FileInputStream(filePath), StandardCharsets.UTF_8))) {

			String line;
			GMan gman = null;
			int dstX = -1, dstY = -1;

			while ((line = br.readLine()) != null) {
				line = line.replace("\uFEFF", "").trim();

				String[] parts = line.split("\\s+");

				if (parts.length == 0)
					continue;

				switch (parts[0]) {
				case "SOURCE":
					int srcX = Integer.parseInt(parts[1]);
					int srcY = Integer.parseInt(parts[2]);
					Direction dir = Direction.valueOf(parts[3]);
					gman = new GMan(srcX, srcY, dir);
					break;

				case "DESTINATION":
					dstX = Integer.parseInt(parts[1]);
					dstY = Integer.parseInt(parts[2]);
					break;

				case "PRINT_POWER":
					if (gman != null && dstX >= 0 && dstY >= 0) {
						int remainingPower = Grid.calculateMinPower(gman, dstX, dstY);
						System.out.println("POWER " + remainingPower);
					} else {
						System.out.println("Invalid input. Please provide valid SOURCE and DESTINATION.");
					}
					break;

				default:
					System.out.println("Unknown command: " + line);
					break;
				}
			}
		} catch (IOException e) {
			System.err.println("Error reading file: " + e.getMessage());
		} catch (Exception e) {
			System.err.println("Processing error: " + e.getMessage());
		}
	}
}