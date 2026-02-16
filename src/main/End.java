package main;

public class End {

	public static String decode(String message) {
		// TODO: decode the message. 
		// Every 11th word after ding is part of the secret message. 

		// TODO: replace "" with something else
		return "";
	}
	
	public static void main(String[] args) {
		String message = "ding secret blah blah blah blah blah blah blah" +
				" blah blah blah message ding";
		message = "When I hear my phone ding I sincerely wish that students read more books about undying unweilding hope which prompts them to learn about the great mystery of you or rather your personal life experiences While its we who are reckless unfettering idiots its greatly preferable that we prioritize the enjoying of life Understanding this great mystery can lead to unlocking this confounding conundrum Implementing this wish creates students of a different class Ding There goes my phone again";
		System.out.println("Decoded message is:\n"+ decode(message)+"***");
	}

}
