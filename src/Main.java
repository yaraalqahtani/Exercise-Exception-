//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws Exception {
    Scanner input = new Scanner(System.in);
    //1+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
    try {
        System.out.println("Input first number:");
        int num1 = input.nextInt();
        System.out.println("Input second number:");
        int num2 = input.nextInt();
        System.out.println(num1 + "+ " + num2 + " = " + (num1 + num2));
        System.out.println(num1 + "- " + num2 + " = " + (num1 - num2));
        System.out.println(num1 + "x " + num2 + " = " + (num1 * num2));
        System.out.println(num1 + "/ " + num2 + " = " + (num1 / num2));
        System.out.println(num1 + "mod " + num2 + " = " + (num1 % num2));
    } catch (InputMismatchException e) {
        System.out.println("enter numbric value");

    } catch (ArithmeticException exception) {
        System.out.println("can not divided to 0");
    }

//2++++++++++++++++++++++++++++++++++++++++++++++++++
    try {
        System.out.println("Input a number:");

        int n = input.nextInt();
        for (int i = 1; i <= 10; i++) {

            System.out.println(i + " x " + n + " = " + (i * n));
        }
    } catch (InputMismatchException e) {
        System.out.println("enter integer value");
    }

//3+++++++++++++++++++++++++++++++++++++++++++++++++++++
    try {
        System.out.println("Input a Radius:");
        double Radius = input.nextDouble();

        double Area = Math.PI * Radius * Radius;
        double Perimeter = 2 * Math.PI * Radius;
        System.out.println("Perimeter is " + Perimeter);
        System.out.println("Area is " + Area);
    } catch (InputMismatchException e) {
        System.out.println("enter double value");
    }
//4+++++++++++++++++++++++++++++++++++++++++++++++++++++++=
    try {
        System.out.println("Enter the count of numbers: ");
        int count = input.nextInt();
        int sum = 0;

        for (int in = 0; in < count; in++) {
            System.out.println("Enter an integer:  ");
            int set = input.nextInt();
            sum = sum + set;
        }
        double average = sum / count;
        System.out.println("The average is:   " + average);
    } catch (InputMismatchException e) {
        System.out.println("enter integer value");
    } catch (ArithmeticException exception) {
        System.out.println("can not divided by zero");
    }
    //5+++++++++++++++++++++++++++++++++++++++++++++++++++++++++
    try {


        System.out.println("Enter an number 1:  ");
        int number1 = input.nextInt();
        System.out.println("Enter an number 2:  ");
        int number2 = input.nextInt();
        System.out.println("Enter an number 3:  ");
        int number3 = input.nextInt();
        int sum1 = number1 + number2;
        try {
            checkSum(sum1, number3);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    } catch (InputMismatchException e) {
        System.out.println("enter integer values");
    }

    //6++++++++++++++++++++++++++++++++++++++++++++++++==
    try {
        input.nextLine();
        System.out.print("Input a word:");
        String word1 = input.nextLine();
        System.out.println("  the word:" + word1);
        for (int q = word1.length() - 1; q >= 0; q--) {
            System.out.print(word1.charAt(q));
        }
        System.out.print("");
    } catch (InputMismatchException e) {
        System.out.println("you should be enter string");
    }

    //7++++++++++++++++++++++++++++++++++++++++++++++++++++
    try {
        System.out.println("Enter a number:");
        int numm1 = input.nextInt();
        oddvseven(numm1);

    } catch (InputMismatchException e) {
        System.out.println("enter integer value");
    }catch (Exception e){
        System.out.println(e.getMessage());
    }

    //8++++++++++++++++++++++++++++++++++++++++++++++++++
    try {
        System.out.println("Enter temperature in Centigrade:");
        double Centigrade = input.nextDouble();
        double Fahrenheit = (Centigrade * 1.8) + 32;
        System.out.println(" temperature in Fahrenheit:" + Fahrenheit);
    } catch (InputMismatchException e) {
        System.out.println("enter double value");
    }

    //9+++++++++++++++++++++++++++++++++++++++++++++++++++++
    System.out.println("Input a string: ");
    String character=input.nextLine();
try {
    System.out.println("Input a number: ");
    int characternum=input.nextInt();
    charnum(character,characternum);

}catch (InputMismatchException e){
    System.out.println("enter ");
} catch (Exception e) {
    System.out.println(e.getMessage());
}

    //10+++++++++++++++++++++++++++++++++++++++++
    try{
        System.out.println(" enter Width" );
        double Width=input.nextDouble();
        System.out.println(" enter Height" );
        double Height=input.nextDouble();
        System.out.println(" Area is "+ Width+"* "+Height+"= "+(Width*Height));
        System.out.println(" Perimeter is 2 * ("+Width+"+ "+Height+") = "+(2*(Width+Height)));

    }catch (InputMismatchException e){
        System.out.println("enter double value");
    }

    //11++++++++++++++++++++++++++++++++++++++++++++++++++++++++++=
    try {
        System.out.println(" enter first int num");
        int fnum = input.nextInt();
        System.out.println(" enter second int num");
        int snum = input.nextInt();
        if (fnum == snum) {
            System.out.println(fnum + " ==" + snum);
        }
        if (fnum != snum) {
            System.out.println(fnum + " !=" + snum);
        }

        if (fnum < snum) {
            System.out.println(fnum + " <" + snum);
        }

        if (fnum <= snum) {
            System.out.println(fnum + " <=" + snum);
        }
        if (fnum > snum) {
            System.out.println(fnum + " >" + snum);
        }
        if (fnum >= snum) {
            System.out.println(fnum + " >=" + snum);
        }
    }catch (InputMismatchException e){
        System.out.println("enter integer ");
    }

    //12++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
try {
    System.out.println(" enter  seconds");
    int second = input.nextInt();
    int hours = second / 3600;
    int r = second % 3600;
    int minutes = r / 60;
    int Seconds = r % 60;
    System.out.println(hours + ":" + minutes + ":" + Seconds);
}catch (InputMismatchException e){
    System.out.println("enter integer value");
}catch (ArithmeticException exception){
    System.out.println("can not divided by zero ");
}

//13++++++++++++++++++++++++++++++++++++++++++++
    try {
        System.out.println(" enter first number");
        int firstnumber = input.nextInt();
        System.out.println(" enter second number");
        int secondnumber = input.nextInt();
        System.out.println(" enter third number");
        int thirdnumber = input.nextInt();
        System.out.println(" enter fourth number");
        int fourthnumber = input.nextInt();
        equalornot(firstnumber,secondnumber,thirdnumber,fourthnumber);
    }catch (InputMismatchException e){
        System.out.println("enter integer");
    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
    //14+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
try{
        System.out.println(" input a number");
        int checknum=input.nextInt();
        check14(checknum);
    }catch (InputMismatchException e){
    System.out.println("enter integer");
    }catch (Exception e) {
    System.out.println(e.getMessage());
}

    //15++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
    int count1=0;
    int count2=0;
    int count3=0;

    System.out.println(" input a number");
    try {


        int numb = input.nextInt();

        while (numb != -1) {
            checnum1(numb);

            if (numb > 0) {
                count1++;
            } else if (numb < 0) {
                count2++;
            } else {
                count3++;
            }
            System.out.println(" input a number");
            numb = input.nextInt();
        }
    }catch (InputMismatchException e){
        System.out.println("enter integer");

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
    //16+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
    try{
    System.out.println("input an integer");
    int inputnumer= input.nextInt();
    String d=String.valueOf(inputnumer);

    for(int j=d.length()-1;j>=0;j--) {

        System.out.print(d.charAt(j));
    }

    }catch (InputMismatchException e){
        System.out.println("enter integer value");

    } catch (StringIndexOutOfBoundsException e) {
        System.out.println("index out of bound");
    }
    //17++++++++++++++++++++++++++++++++++++++++++++++
    System.out.println("enter the numbers or -1 to stop");

    int numbber=input.nextInt();
    int largest=numbber;
    int smalest=numbber;
    boolean hasNumbers = false;
    try {
        while (true){
     checnumber(numbber);
            hasNumbers=true;
        if (numbber>largest){
            largest=numbber;

        }
    if (numbber<smalest){
        smalest= numbber;
    }
}

    }catch (InputMismatchException e){
        System.out.println("enter intger value");
}catch (Exception e){
        System.out.println(e.getMessage());
    }
    if (hasNumbers) {
        System.out.println("large " + largest);
        System.out.println("smallest " + smalest);
    } else {
        System.out.println("No numbers entered.");
    }

    //18++++++++++++++++++++++++++++++++++++++++++++
    try {
        System.out.println(" enter string ");
        String ll= input.nextLine();
        int count4=0;
        int i;
        for ( i = 0; i < ll.length(); i++) {
            if (ll.charAt(i) == 'a') {
                count4++;}}
        System.out.println("  Number of"+"a"+count4);
            try {
                found(count4);
            }catch (Exception e){
                System.out.println(e.getMessage());
            }



    }catch (InputMismatchException e){
        System.out.println("enter string ");

    }

}//end main

//5++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
public static void checkSum(int sum1,int number3) throws Exception{
    if (sum1==number3){
        System.out.println("The result is:"+true);
    }
    else {

        throw new Exception( "The result is:"+ false);

    }

}
//7+++++++++++++++++++++++++++++++++++++++++++++++
public static void oddvseven(int numm1){
    try{
        if (numm1%2==0){
            throw new Exception(" The number is Even");

        }
        else {
            throw new Exception(" The number is odd");

        }


}catch (Exception e){
        System.out.println("it is zero ");

    }
}
//9++++++++++++++++++++++++++++++++++++++++++++++++++=
public static void charnum(String character,int characternum) throws Exception {

    if (characternum>=0&&characternum<=character.length()-1){
        System.out.println(""+character.charAt(characternum));
        }
        else {
        throw new Exception(" wrong value" );
    }
}

//13++++++++++++++++++++++++++++++++++++++++++++++++++
public static void equalornot(int firstnumber,int secondnumber,int thirdnumber ,int fourthnumber){
    try {
        if (firstnumber == secondnumber && secondnumber == thirdnumber && thirdnumber == fourthnumber) {
            System.out.println("number are equals");
        } else {
            throw new Exception ("number are not equals");
        }
    }catch (Exception e){
        System.out.println("wrong ");
    }
    }
    //14++++++++++++++++++++++++++++++++++++++++++
public static void check14(int checknum) throws Exception{
    if (checknum > 0) {
       throw new Exception(" Number is positive");
    }
    if (checknum < 0) {
        throw new Exception(" Number is negative");
    }
    throw new Exception("Number is zero");
}
    //15+++++++++++++++++++++++++++++++++++++++++
    public static void checnum1(int numb)throws Exception {
if(numb==-1){
    throw new  Exception("stop");
}

    }
    //17++++++++++++++++++++++++++++++++++++++++++++
public static void checnumber(int numbber)throws Exception {

    if (numbber == -1) {
        throw new Exception("stop");
    }

}


    //18++++++++++++++++++++++++++++++++++++++++++
public static void found (int count4) throws Exception {

        if (count4==0){
            throw new Exception("not found");
        }

}