package com.gman;

public class GMan {

	private int x;

	private int y;

	private Direction direction;

	public GMan(int x, int y, Direction direction) {

		this.x = x;

		this.y = y;

		this.direction = direction;

	}

	public int getX() {

		return x;

	}

	public int getY() {

		return y;

	}

	public Direction getDirection() {

		return direction;

	}

	public void setPosition(int x, int y) {

		this.x = x;

		this.y = y;

	}

	public void setDirection(Direction direction) {

		this.direction = direction;

	}

	public int calculateTurns(Direction targetDirection) {

		int turns = 0;

		if (this.direction != targetDirection) {

			if (this.direction == Direction.N) {

				if (targetDirection == Direction.E || targetDirection == Direction.W) {

					turns = 1;

				} else if (targetDirection == Direction.S) {

					turns = 2;

				}

			} else if (this.direction == Direction.E) {

				if (targetDirection == Direction.S || targetDirection == Direction.N) {

					turns = 1;

				} else if (targetDirection == Direction.W) {

					turns = 2;

				}

			} else if (this.direction == Direction.S) {

				if (targetDirection == Direction.W || targetDirection == Direction.E) {

					turns = 1;

				} else if (targetDirection == Direction.N) {

					turns = 2;

				}

			} else if (this.direction == Direction.W) {

				if (targetDirection == Direction.N || targetDirection == Direction.S) {

					turns = 1;

				} else if (targetDirection == Direction.E) {

					turns = 2;

				}

			}

		}

		return turns;

	}

}
