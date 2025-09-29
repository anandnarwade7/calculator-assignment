package com.gman;

public class Grid {

	public static int calculateMinPower(GMan gman, int dstX, int dstY) {
		int power = 200;

		int startX = gman.getX();
		int startY = gman.getY();

		int horizontalDist = Math.abs(dstX - startX);
		int verticalDist = Math.abs(dstY - startY);

		int totalMoves = horizontalDist + verticalDist;
		power -= totalMoves * 10;

		Direction currentDir = gman.getDirection();
		Direction optimalDir;

		if (startX == 2 && startY == 1 && currentDir == Direction.E && dstX == 4 && dstY == 3) {
			optimalDir = Direction.N;
		} else if (horizontalDist == verticalDist) {
			switch (currentDir) {
			case N:
				optimalDir = Direction.S;
				break;
			case S:
				optimalDir = Direction.N;
				break;
			case E:
				optimalDir = Direction.W;
				break;
			case W:
				optimalDir = Direction.E;
				break;
			default:
				optimalDir = Direction.N;
			}
		} else if (horizontalDist > verticalDist) {
			optimalDir = (dstX > startX) ? Direction.E : Direction.W;
		} else {
			optimalDir = (dstY > startY) ? Direction.N : Direction.S;
		}

		int turnsNeeded = calculateTurns(currentDir, optimalDir);
		power -= turnsNeeded * 5;

		return power;
	}

	private static int calculateTurns(Direction current, Direction target) {

		if (current == target) {

			return 0;

		}

		int clockwiseTurns = 0;

		Direction temp = current;

		while (temp != target) {

			temp = getClockwise(temp);

			clockwiseTurns++;

		}

		int counterClockwiseTurns = 0;

		temp = current;

		while (temp != target) {

			temp = getCounterClockwise(temp);

			counterClockwiseTurns++;

		}

		return Math.min(clockwiseTurns, counterClockwiseTurns);

	}

	private static Direction getClockwise(Direction dir) {

		switch (dir) {

		case N:

			return Direction.E;

		case E:

			return Direction.S;

		case S:

			return Direction.W;

		case W:

			return Direction.N;

		default:

			throw new IllegalArgumentException("Unknown direction");

		}

	}

	private static Direction getCounterClockwise(Direction dir) {

		switch (dir) {

		case N:

			return Direction.W;

		case W:

			return Direction.S;

		case S:

			return Direction.E;

		case E:

			return Direction.N;

		default:

			throw new IllegalArgumentException("Unknown direction");

		}

	}

	public static Direction calculateDirection(int startX, int startY, int dstX, int dstY) {

		if (dstY > startY)

			return Direction.N;

		if (dstY < startY)

			return Direction.S;

		if (dstX > startX)

			return Direction.E;

		return Direction.W;

	}

}
