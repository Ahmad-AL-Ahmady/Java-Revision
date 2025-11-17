import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
//  static int x = 3;
//  Class variables => Same value across all methods/objects in the class


    public static void main(String[] args) {
//         Shopping cart
//        System.out.print("Please enter your item's name: ");
//        String name = scanner.nextLine();
//
//        System.out.print("Please enter your item's price: ");
//        double price = scanner.nextDouble();
        //
//        System.out.print("Please enter your item's quantity: ");
//        int quantity = scanner.nextInt();
//
//        System.out.println("\nYour just bought : $" + String.format("%.2f",price*quantity) + " of " + name);
//        scanner.close();

//        Random random = new Random();
//        for(int i=0; i<10; i++) {
//            int num = random.nextInt(1,7);
//            System.out.println("The number is " + num);
//        }
        // Compound Interest
//        double principal;
//        double rate;
//        String name = "        ahmad        ";
//        String actualName = name.substring(8,13);
//        System.out.print(name.trim().toUpperCase().replaceAll("A","a"));
//        System.out.print(actualName);

        // Email Indexer
//        System.out.print("Enter your email: ");
//        String email = scanner.nextLine();
//        String name = null;
//        String domain = null;
//        if (email.contains("@")) {
//            name = email.substring(0,email.indexOf("@"));
//            name = String.join(" ", name.split("\\."));
//            domain = email.substring(email.indexOf("@") + 1);
//        } else {
//            System.out.println("Invalid mail address");
//        }
//
//        System.out.printf("Your name is: %s,\nWhile your domain is: %s.\n", name, domain);
        // username must be 4-12 char
        // username must not contain "_" or " "
//
//        System.out.print("Enter Username: ");
//        String username = scanner.nextLine();
//
//        if(username.length() < 3 || username.length() > 12 || username.contains(" ") || username.contains("_")) {
//            System.out.println("Invalid Username");
//        } else {
//            System.out.println("Valid");
//        }

        // Number Guessing Game

//        Random random = new Random();
//        int randomNumber = random.nextInt(1,11);
//
//        int guess,attempts=0;
//        boolean gameOver = false;
//
//        System.out.println("You have 5 attempts, Try to figure out the random number from 1 to 10.");
//        while(attempts<=5){
//            System.out.print("Enter guess: ");
//            guess = scanner.nextInt();
//            if (guess == randomNumber){
//                System.out.println("You guessed the correct answer.");
//                gameOver = true;
//                break;
//            }
//            else if  (guess > randomNumber){
//                System.out.println("You guessed higher.");
//            } else{
//                System.out.println("You guessed lower.");
//            }
//            attempts++;
//        }
//
//        if (gameOver == false) {
//            System.out.printf("Unfortunately, You didn't get it. The number was %d", randomNumber);
//        }
//
//
//

        // Methods
//        happy_birthday("ahmad",24);
//        System.out.println("\n==============================\n");
//        happy_birthday("ahmad",24,"Martha");

        // Variable Scopes
//        int x = 1; // This is Local Scope
//
//        fn(); // Output: 2
//        System.out.println("From main: "+x);

        // BANKING APP
        // 1. Declare Variables
//        double balance = 0;
//        boolean isRunning = true;
//        int choice;
//
//        // 2. Display Menu
//        while (isRunning) {
//            System.out.println("*****************************\n" +
//                    "Welcome to your Bank Account.\n" +
//                    "*****************************\n" +
//                    "What do you want to do?\n" +
//                    "1. Check Balance\t 2. Withdraw\n" +
//                    "3. Deposit\t         4. Exit\n" +
//                    "*****************************");
//
//            // 3. Process User Choice
//            System.out.print("Please enter your choice: ");
//            choice = scanner.nextInt();
//
//            switch (choice) {
//                case 1 -> showBalance(balance);
//                case 2 -> balance = withdraw(balance);
//                case 3 -> balance += deposit();
//                case 4 -> isRunning = false;
//                default -> System.out.println("Invalid choice");
//            }
//        }
//
//        // Exit Message
//        System.out.println("Thank you for using our bank. Goodbye!");
//        Arrays in Java
//        String[] fruits = {"Apple", "Banana", "Strawberry", "Orange"};
//        ArrayList<String> fruitsList = new ArrayList<>();
//        fruitsList.add("apple");
//        fruitsList.add("banana");
//        fruitsList.add("strawberry");
//        fruitsList.add("orange");
//
//        Arrays.sort(fruits);
//        fruitsList.sort(Comparator.naturalOrder());   This is one way of doing it
//        Collections.sort(fruitsList);                 This is another way of doing it
//        fruitsList.sort(null);  // Easiest way of doing it
//        fruitsList.reversed(); For reversed results
//
//        Arrays.fill(fruits,"Pineapples");
//
//        for (String fruit : fruitsList) { // Enhanced For Loop == For Each Loop
//            System.out.println(fruit);
//        }
//
//        System.out.println(fruits[0]);
//        System.out.println(fruitsList.size());
//        System.out.println("Please enter a number between 1 and 100");
//        int number = scanner.nextInt();
//        scanner.nextLine();
//
//        String[] foods = new String[number];
//
//        System.out.println("Please enter food names: ");
//        for (int i = 0; i < foods.length; i++) {
//            foods[i] = scanner.nextLine();
//        }
//
//        for (String food: foods) {
//            System.out.println(food);
//        }


//        int[] numbers= new int[5];
//        int target;
//        boolean flag = false;
//
//        System.out.println("Enter 5 integers: ");
//        for (int i = 0; i < numbers.length; i++) {
//            numbers[i]= scanner.nextInt();
//        }
//        System.out.print("Enter the search target: ");
//        target = scanner.nextInt();
//
//
//
//        for  (int i = 0; i < numbers.length; i++) {
//            if(numbers[i]==target) {
//                System.out.println("The number "+target+" is found at index "+i);
//                flag = true;
//                break;
//            }
//        }
//
//        if(!flag) {
//            System.out.println("The number "+target+" is not found");
//        }

        // Varargs
//        System.out.println(add(1,2));
//        System.out.println(add(1,2,1));
        // SLOT MACHINE
//        int balance = 100;
//        int bet;
//        int payout;
//        String playAgain;
//        String[] row;
//
//        System.out.println("*****************************");
//        System.out.println(" Welcome to the Slot Machine ");
//        System.out.println("  Symbols : 🫐 🍅 🫒 🍆 🌽  ");
//        System.out.println("*****************************");
//
//        while (balance > 0) {
//            System.out.println("Current Balance: $" + balance);
//            System.out.print("Place your bet: ");
//            bet = scanner.nextInt();
//            scanner.nextLine();
//            if (bet > balance) {
//                System.out.println("Insufficient balance");
//            } else if (bet <= 0) {
//                System.out.println("Can't bet in negative");
//            } else {
//                balance -= bet;
//            }
//
//            System.out.println("Spinning...");
//            row = spinRow();
//            printRow(row);
//            payout = getPayout(row, bet);
//
//            if (payout > 0) {
//                System.out.println("You won $" + payout);
//                balance += payout;
//            } else {
//                System.out.println("You lost this round");
//            }
//            System.out.print("Want to play again? (Y/N): ");
//            playAgain = scanner.nextLine().toUpperCase();
//            if (!playAgain.equals("Y")) {
//                break;
//            } else {
//                continue;
//            }
//        }
//        System.out.print("Game Over! Your final balance was: $" + balance);
        // OOP
//        Car car = new Car("Hyundai", "Accent", 1999, 100000,true);
//        car.intro();
//
//        Student student1 = new Student("Ahmad", 23,3.2,true);
//        Student student2 = new Student("Mohammed", 24,3.0);
//
//        System.out.println(student1.toString());
//        System.out.println(student2.toString());

//        Friend friend1 = new Friend("Ahmad");
//        Friend friend2 = new Friend("Salma");
//        Friend friend3 = new Friend("Omar");
//        Friend friend4 = new Friend("Leka");
//
//        Friend.getNumOfFriends();
        // Example on Shallow and Deep Copy
//        User user1 = new User("Ahmad", "a1@gmail.com", 20);
//        user1.hobbies.add("Reading");
//        // user1.email points to String object "a1@gmail.com"
//
//        User user2 = new User(user1);
//        // user2.email ALSO points to the SAME String object "a1@gmail.com"
//
//
//        user2.display();
//        user1.hobbies.add("Swimming");
//
//        user1.setEmail("a2@gmail.com");
//        // This does: user1.email = "a2@gmail.com"
//        // Creates a NEW String object "a2@gmail.com"
//        // user1.email now points to the NEW object
//        // user2.email still points to the OLD "a1@gmail.com" object
//
//
//        user2.display();
//        user1.display();
        // Inheritance
//        Dog dog1 = new Dog();
//        Animal dog2 = new Dog();
//
//        dog1.eat();
//        dog2.eat();
//
//        Person person = new Person("Tom", "Riddle");
//        Student student = new Student("Harry", "Potter ", 3.5);
//        Employee employee = new Employee("Rubeus","Hagrid",3500);
//
//        person.showName();
//        student.showName();
//        employee.showName();
        // Abstraction
//        Shape shape1 = new Shape(); // Error: 'Shape' is abstract; cannot be instantiated
//        Shape shape2 = new Triangle();
//        // You're not creating a Shape object, you're creating a Triangle object and using a Shape reference to point to it. The abstract class just defines the "contract" - the concrete class provides the actual object

        // INTERFACES
//        Hawk hawk = new Hawk();
//        Rabbit rab = new Rabbit();
//        Fish fish = new Fish();
//
//        rab.flee();
//        hawk.hunt();
//        rab.eat();
//        fish.flee();
//        fish.hunt();
        // RUNTIME POLYMORPHISM
        // Overriding → enables → Runtime Polymorphism
        // Runtime polymorphism = "one interface, many implementations, decided at runtime"
        // Overriding = the technique that makes runtime polymorphism possible
        // Overloading (Compile-time Polymorphism)
//        Animal animal;
//
//        System.out.print("Choose the type of animal (1. dog / 2. cat): ");
//        int choice = scanner.nextInt();
//
//        if (choice == 1) {
//            animal = new Dog();
//            animal.speak();
//        } else if (choice == 2) {
//            animal = new Cat();
//            animal.speak();
//        } else {
//            System.out.println("Invalid choice");
//        }
//        // Aggregation (has-a)
//        Book book1 = new Book("Harry potter", 350);
//        Book book2 = new Book("Lilies and Tulips", 200);
//        Book book3 = new Book("Pride & Prejudice", 500);
//
//        Book[] books = {book1, book2, book3};
//        for (Book book : books) {
//            System.out.println(book.display());
//        }
//
//        Library library = new Library("NYC Public Library",1897, books);
//        library.display();
//
//        // in Aggregation both objects can live independently without the other
//        // Composition (part-of)
//        // Opposite of Aggregation the Composition relationship states that one object can't stay without the other
//        // example: it's like a car and an engine => they both need each other
        // Wrapper classes => wrap primitive datatypes in classes to get the benefit of them
//
//        // Autoboxing
//        Integer a = 125;
//        Double b = 3.14;
//        Character c = 'a';
//        Boolean d = true;
//        String e = "Pizza";
//
//        // Unboxing
//        int x = a; // Integer => int
//
//        // toString in wrapper classes
//        String f = a.toString();
//        String g = b.toString();
//
//        System.out.println(f+g);
//
//        // parsing
//        int z = Integer.parseInt(f);
//        ArrayList<String> fruits = new ArrayList<>();
//        fruits.add("Apple");
//        fruits.add("Orange");
//        fruits.add("Watermelon");
//        fruits.add("Pear");
//        fruits.add("Strawberry");
//
//        fruits.set(0,"Mango");
//        fruits.remove(0);
//        Collections.shuffle(fruits);
//
//        for(String fruit : fruits){
//            System.out.println(fruit);
//        }
        // Exceptions => interrupts we handle it by using (try, catch)
//
//        try { // we try to run this code without errors
//            System.out.print("Enter a number: ");
//            int number = scanner.nextInt();
//            System.out.println(number);
//        }
//        catch (InputMismatchException e){ // could write multiple catch
//            System.out.println("Please enter a number");
//        }
//        catch (Exception e) { // will work if the try fails
//            System.out.println("Error: " + e.getMessage() + " 💥");
//        }
//        finally { // will always work at the end
//            System.out.println("Thanks for playing!");
//        }

        // File handling | How to write a file in java
        // File Writer


//        try (FileWriter fileWriter = new FileWriter("C:\\Users\\ahmad\\OneDrive\\Desktop\\test.txt")) {
//            fileWriter.write("Hello World. I like Pizza!");
//            System.out.println("File has been written to: " + fileWriter.toString());
//        }
//        catch (IOException e) {
//            System.out.println("Couldn't Write file!");
//            e.printStackTrace();
//        }

        // File handling | How to read a file in java
        // BufferedReader
//
//        String filePath = "C:\\Users\\ahmad\\OneDrive\\Desktop\\test.txt";
//        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath))) {
//            String line;
//            while ((line = bufferedReader.readLine()) != null) {
//                System.out.println(line);
//            }
//        }
//        catch (Exception e){
//            System.out.println("Error opening file");
//            e.printStackTrace();
//        }

        // MUSIC PLAYER APP
//
//        String filepath = "src\\sound.wav";
//        File file = new File(filepath);
//
//        try (AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);) {
//            // Load the clip
//            Clip clip = AudioSystem.getClip();
//            clip.open(audioStream);
//
//            // Play the clip
//           clip.start(); // but it will quit in a second - so we add the following
//
//            String response = "";
//            while (!response.equals("Q")) {
//                System.out.println("P = Play");
//                System.out.println("S = Stop");
//                System.out.println("R = Reset");
//                System.out.println("Q = Quit");
//                System.out.print("Enter your choice: ");
//
//                response = scanner.nextLine().toUpperCase();
//
//                switch (response) {
//                    case "P" -> clip.start();
//                    case "S" -> clip.stop();
//                    case "R" -> clip.setMicrosecondPosition(0);
//                    case "Q" -> clip.close();
//                    default -> System.out.println("invalid choice");
//                }
//            }
//        } catch (FileNotFoundException e) {
//            System.out.println("File not found");
//            throw new RuntimeException(e);
//        } catch (UnsupportedAudioFileException e) {
//            System.out.println("Unsupported Audio File");
//            throw new RuntimeException(e);
//        } catch (IOException e) {
//            System.out.println("Something went wrong ");
//        } catch (LineUnavailableException e) {
//            System.out.println("Unable to Access resource");
//            throw new RuntimeException(e);
//        } finally {
//            System.out.println("Bye 👋");
//        }
//        LocalDate localDate = LocalDate.now();
//        LocalTime localTime = LocalTime.now();
//        LocalDateTime localDateTime = LocalDateTime.now();
//        Instant instant = Instant.now(); // UTC
//
//        System.out.println(localDateTime);
//        System.out.println(localTime);
//        System.out.println(localDate);
//        System.out.println(instant);
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
//
//        String newDate = localDateTime.format(formatter);
//        System.out.println(newDate);
//        Clock clock = new Clock(); // Threading using the Thread class
        // Anonymous class
//        Dog dog1 = new Dog();
//        Dog dog2 = new Dog(){
//            @Override
//            public void speak(){
//                System.out.println("I am Dog!");
//            }
//        };
//
//        dog1.speak();
//        dog2.speak();
//        Timer timer = new Timer();
//        TimerTask timerTask = new TimerTask() {
//            @Override
//            public void run() {
//                System.out.print("Hello: Time now is: ");
//                LocalDateTime now = LocalDateTime.now();
//                DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
//                System.out.println(now.format(dtf));
//
//                if (LocalTime.of(19,3,50).equals(LocalTime.now().truncatedTo(ChronoUnit.SECONDS))){
//                    timer.cancel();
//                }
//            }
//        };
//
//        timer.schedule(timerTask,3000,1000);
        // HASHMAPS
//        HashMap<String, Double> map = new HashMap<>();
//        map.put("apple", 0.60);
//        map.put("orange", 0.90);
//        map.put("pear", 0.80);
//
//        map.remove("apple");
//        System.out.println(map.get("apple"));
//        if (map.containsKey("coconut")) {
//            System.out.println(map.get("apple"));
//        } else {
//            System.out.println("Key not found");
//        }
//        System.out.println(map.containsValue(1.0));
//        System.out.println(map.size());
//
//        for (String key : map.keySet()) {
//            System.out.println(key + ": $" + map.get(key));
//        }
//        System.out.println(map);
        // ENUMS
//        Day day = Day.SUNDAY;
//        System.out.println(day + ": " + day.getDayNumber());

        // Threads (Runnable)
//        MyRunnable myRunnable = new MyRunnable();
//        Thread thread = new Thread(myRunnable);
//        thread.setDaemon(true);
//        thread.start();
//
//        System.out.print("You have 5 seconds to enter your name: ");
//        String name = scanner.nextLine();
//        System.out.println("Hello, " + name);

        // MultiThreading
//        MyRunnable myRunnable = new MyRunnable();
//        Thread thread1 = new Thread(new MyRunnable("ping"));
//        Thread thread2 = new Thread(new MyRunnable("pong"));
//
//        System.out.println("GAME START");
//        thread1.start();
//        thread2.start();
//        try{
//            thread1.join();
//            thread2.join();
//        }catch (InterruptedException e){
//            System.out.println("GAME INTERRUPTED");
//        }
//        System.out.println("GAME OVER");

        // JAVA ALARM CLOCK
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarmTime = null;
        String filePath = "";

        while (alarmTime == null) {
            try {
                System.out.print("Enter time (HH:MM:SS): ");
                String time = scanner.nextLine();

                alarmTime = LocalTime.parse(time, formatter);
                System.out.println("Alarm set for: " + alarmTime);
            } catch (DateTimeParseException e) {
                System.out.println("Error: " + e.getMessage() + "\nInvalid time format. Please enter the time in ths format (HH:MM:SS).");
            }
        }
        AlarmClock alarmClock = new AlarmClock(alarmTime,filePath,scanner);
        Thread alarmClockThread = new Thread(alarmClock);
        alarmClockThread.start();

//        scanner.close();
    }

//    // 4. showBalance()
//    static void showBalance(double balance) {
//        System.out.printf("Your balance is: $%,.2f\n\n",balance);
//    }
//    // 5. deposit()
//    static double deposit() {
//        double amount;
//
//        System.out.print("Please enter the amount you want to deposit: ");
//        amount = scanner.nextDouble();
//
//        if(amount < 0) {
//            System.out.println("Amount cannot be negative");
//            return 0;
//        } else {
//            return amount;
//        }
//    }
//    // 6. withdraw()
//    static double withdraw(double balance) {
//        double amount;
//
//        System.out.print("Please enter the amount you want to withdraw: ");
//        amount = scanner.nextDouble();
//
//        if(amount < 0) {  // Add negative check
//            System.out.println("Amount cannot be negative");
//            return balance;  // Return unchanged balance
//        } else if(balance < amount) {
//            System.out.println("Insufficient funds");
//            return balance;  // Return unchanged balance
//        } else {
//            System.out.printf("Successfully withdrew $%,.2f\n\n", amount);
//            return balance - amount;
//        }
//    }


//    static void fn(){
//        int x = 2;
//        System.out.println(x);
//    }
//    static void happy_birthday(String name,int age){ // this is static to be able to use it in main function
//        String rightName = name.substring(0,1).toUpperCase()+name.substring(1);
//
//        System.out.printf("Happy Birthday to you %s!\n", rightName) ;
//        System.out.println("Happy Birthday dear " + rightName + "!");
//        System. out.printf("You are %d years old!\n",age);
//        System.out.println("Happy Birthday to you! XoX");
//    } // Oveloading a  method (writing the same **Signature** but different **Parameters**)
//    static void happy_birthday(String name,int age, String momName){ // this is static to be able to use it in main function
//        String rightName = name.substring(0,1).toUpperCase()+name.substring(1);
//        String rightMomName = momName.substring(0,1).toUpperCase()+momName.substring(1);
//
//
//        System.out.printf("Happy Birthday to you %s!\n", rightName) ;
//        System.out.println("Happy Birthday dear " + rightName + "!");
//        System.out.println("Thank " + rightMomName + " for giving birth to you at this day!");
//        System. out.printf("You are %d years old!\n",age);
//        System.out.println("Happy Birthday to you! XoX");
//    }
//  static int add(int ...numbers){
//        int sum = 0;
//        for (int number : numbers){
//            sum += number;
//        }
//        return sum;
//    }
//
//    static String[] spinRow() {
//        Random random = new Random();
//        String[] row = new String[3];
//        String[] symbols = {"🫐", "🍅", "🫒", "🍆", "🌽"};
//
//        for (int i = 0; i < row.length; i++) {
//            row[i] = symbols[random.nextInt(0, symbols.length)];
//        }
//
//        return row;
//    }
//
//    static void printRow(String[] row) {
//        System.out.println("**************");
//        System.out.println(" " + String.join(" | ", row));
//        System.out.println("**************");
//    }
//
//    static int getPayout(String[] row, int bet) {
//        if (row[0].equals(row[1]) && row[2].equals(row[1])) {
//            return switch (row[0]) {
//                case "🫐" -> bet * 3;
//                case "🍅" -> bet * 4;
//                case "🫒" -> bet * 5;
//                case "🍆" -> bet * 10;
//                case "🌽" -> bet * 20;
//                default -> 0;
//            };
//        } else if (row[0].equals(row[1])) {
//            return switch (row[0]) {
//                case "🫐" -> bet * 2;
//                case "🍅" -> bet * 3;
//                case "🫒" -> bet * 4;
//                case "🍆" -> bet * 5;
//                case "🌽" -> bet * 10;
//                default -> 0;
//            };
//        } else if (row[2].equals(row[1])) {
//            return switch (row[1]) {
//                case "🫐" -> bet * 2;
//                case "🍅" -> bet * 3;
//                case "🫒" -> bet * 4;
//                case "🍆" -> bet * 5;
//                case "🌽" -> bet * 10;
//                default -> 0;
//            };
//        }
//
//        return 0;
//    }

}