package com;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
	static ArrayList<Integer> userNums = new ArrayList<>();
	static ArrayList<Integer> comNums = new ArrayList<>();

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		// ユーザーが、exitが入力されるまで繰り返す
		while (true) {
			//	前回の入力をリセット			
			userNums.clear();
			//	COMの数字を生成
			comNums = generateNumbers();

			System.out.println("\n新しいゲームを開始します");
			System.out.println("0~9の数字を10個入力してください ('exit'で終了):");

			//   ユーザーの入力を10回受け取るロジック
			for (int i = 0; i < 10; i++) {
				while (true) {
					System.out.print((i + 1) + "個目の数字: ");
					String input = scanner.next();

					// exitが入力された場合は終了
					if (input.equalsIgnoreCase("exit")) {
						System.out.println("プログラムを終了します。");
						scanner.close();
						System.exit(0);
					}

					// 数字入力判定
					try {
						int val = Integer.parseInt(input);
						if (val >= 0 && val <= 9) {
							userNums.add(val);
							break; // OKなら次の入力へ
						} else {
							System.out.println("\u001B[31m※0~9の範囲で入力してください\u001B[0m");
						}
					} catch (NumberFormatException e) {
						System.out.println("\u001B[31m※数字か 'exit' を入力してください\u001B[0m");
					}
				}
			}
			// 抽選ロジック
			Result result = checkResult(userNums, comNums);
			// 表示
			System.out.println("\nUSER:" + userNums);
			System.out.println("COM:" + comNums);
			// 判定
			System.out.println(result.message);

			// 次のゲームへ（exitを入力するまでループ)
			System.out.println("\nもう一度プレイしますか？ 'exit'で終了、Enterで続行");
			//改行をダミーで消費
			scanner.nextLine();
			String next = scanner.nextLine();
			if (next.equalsIgnoreCase("exit")) {
				System.out.println("プログラムを終了します。");
				scanner.close();
				System.exit(0);
			}
		}
	}

	// ランダムで0~9の数字10個を生成(重複OK)
	public static ArrayList<Integer> generateNumbers() {
		List<Integer> numbers = new ArrayList<>();
		Random rand = new Random();

		while (numbers.size() < 10) {
			numbers.add(rand.nextInt(10));
		}
		return new ArrayList<>(numbers);
	}

	// 抽選結果の判定ロジック
	public static Result checkResult(ArrayList<Integer> userNums, ArrayList<Integer> comNums) {
		boolean isStraight = true;
		for (int i = 0; i < userNums.size(); i++) {
			if (!userNums.get(i).equals(comNums.get(i))) {
				isStraight = false;
				break;
			}
		}

		//  それぞれの抽選結果を参照
		ArrayList<Integer> sortedUser = new ArrayList<>(userNums);
		ArrayList<Integer> sortedCom = new ArrayList<>(comNums);
		Collections.sort(sortedUser);
		Collections.sort(sortedCom);
		//  結果に表示する内容
		boolean isBox = !isStraight && sortedUser.equals(sortedCom);
		if (isStraight)
			return new Result("straight", "ストレート！おめでとうございます！");
		if (isBox)
			return new Result("box", "ボックス！惜しいです！");
		return new Result("miss", "ハズレです");
	}

	// 判定結果クラス
	static class Result {
		String type;
		String message;

		Result(String type, String message) {
			this.type = type;
			this.message = message;
		}
	}
}