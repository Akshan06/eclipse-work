package friday;

enum FoodChoice {
	Chinese,
	Indian,
	Continental
};

public class Enum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FoodChoice choice=FoodChoice.Chinese;
		if(choice.equals(FoodChoice.Chinese)) {
			
			System.out.println("You chose chinese");
			
		}

	}

}
