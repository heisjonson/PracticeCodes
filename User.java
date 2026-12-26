public class User{

	private String name;
	private String address;
	private int age;
	public int score;

	public User (String name, String address, int age, int score){

		this.name = name;
		this.address = address;
		this.age = age;
		this.score = score;
	}

	public void setName(String name){
		this.name = name;
	}
	
	public String getName(){
		return name;
	}

	public void setScore(int score){
		validateAge(score);
		this.score = score;

	}

	public int getAge(){
		validateAge(age);
		return age;
	}

	public String toString(){
		return String.format("Name: %s%nAddress: %s%nAge: %d%nScore: %d%n", 
			name, address, age, score);
	}
	private static void validateScore(int score){
		if (score < 0 && score > 100){
			throw new IllegalArgumentException("Input score between 1 and 100");
		}
	}
	private static void validateAge(int age){
		if (age < 0){
			throw new IllegalArgumentException("Input age between 1 and Above");
		}
	}

}