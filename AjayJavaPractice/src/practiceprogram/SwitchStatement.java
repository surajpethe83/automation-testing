package practiceprogram;

public class SwitchStatement {

	public static void main(String[] args) {

		int n = 5;

		switch (n) {

		case 1: {
			System.out.println("Monday");
			break;
		}
		case 2: {
			System.out.println("Tuesday");
			break;
		}
		case 3: {
			System.out.println("Wednesday");
			break;
		}
		case 4: {
			System.out.println("Thursday");
			break;
		}
		case 5: {
			System.out.println("Friday");
			break;
		}
		case 6: {
			System.out.println("Saturday");
			break;
		}
		case 7: {
			System.out.println("Sunday");
			break;
		}
		default: {
			System.out.println("Invalid number provided");
		}

		}

		String s = "Thursday";

		switch (s) {

		case "Monday": {
			System.out.println("1st day");
			break;
		}

		case "Tuesday": {
			System.out.println("2nd day");
			break;
		}

		case "Wednesday": {
			System.out.println("3rd day");
			break;
		}

		case "Thursday": {
			System.out.println("4th day");
			break;
		}

		case "Friday": {
			System.out.println("5th day");
			break;
		}

		case "Saturday": {
			System.out.println("6th day");
			break;
		}

		case "Sunday": {
			System.out.println("7th day");
			break;
		}

		default: {
			System.out.println("Invalid day provided");
		}

		}
	}

}
