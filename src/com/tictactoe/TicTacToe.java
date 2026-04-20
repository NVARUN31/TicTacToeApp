package com.tictactoe;

import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {

        char[][] board = {
            {'-', '-', '-'},
            {'-', 'X', '-'},
            {'-', '-', '-'}
        };

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter row (0-2): ");
        int row = sc.nextInt();

        System.out.print("Enter column (0-2): ");
        int col = sc.nextInt();

        if (row >= 0 && row < 3 && col >= 0 && col < 3) {

            if (board[row][col] == '-') {
                System.out.println("Valid Move");
            } else {
                System.out.println("Cell Already Occupied");
            }

        } else {
            System.out.println("Invalid Index");
        }
    }
}