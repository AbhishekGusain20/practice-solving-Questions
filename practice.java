import java.util.Scanner;

 //reverse string 
public class practice {

public class practice {
    public static void reverseString(int size) {
        Scanner sc = new Scanner(System.in);

        String[] array = new String[size];

        System.out.println("Enter elements:");

        for (int i = 0; i < array.length; i++) {
            array[i] = sc.nextLine();
        }

        System.out.println("Original array:");

        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }

        System.out.println("Reverse array:");

        for (int i = array.length - 1; i >= 0; i--) {
            System.out.println(array[i]);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size:");
        int size = sc.nextInt();
        reverseString(size);
    }
}






//  toLowerCase String

public class practice{
    public static  String toLowerCase(String name){
        System.out.println(name.toLowerCase());
        return name.toLowerCase();
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter word");
        String name = sc.next();
        toLowerCase(name);
    }
}










//Count vowels

public class practice{
    public static void countVowels(String word){
        int count = 0;
        for(int i=0; i<word.length(); i++){
     if(word.charAt(i) == 'a' || word.charAt(i) == 'e' || word.charAt(i) == 'i' || word.charAt(i) == 'o' || word.charAt(i) == 'u'){
     count++;
     }

        }
        System.out.println("total vowels is: "+ " "+ count);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter ");
        String word = sc.nextLine();
        countVowels(word);
    }

}







//reverse String using StringBuilder

 public class practice{

} 

    public class practice{

        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter String");
            String hnjii = sc.next();
            StringBuilder sb = new StringBuilder(hnjii);
            System.out.println(sb);
            sb.reverse();
            System.out.println("reverse : " + sb);
        }

    }







    }      
   
        



        // palindrome
        public class practice{
            public static void palindrome(String word){
        StringBuilder sb = new StringBuilder(word);
        sb.reverse();
        String reverse = sb.toString();
        System.out.println(reverse);
        if(word.equals(reverse)){
        System.out.println(" palindrome");
        }else{
            System.out.println("not palindrome");
        }
            }
            public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter String");
             String word = sc.next();
             System.out.println(word);
             palindrome(word);
            }

        }

        } 




 //Count even and odd numbers in an array.

             public class practice{
                public static void main(String[] args) {
                    Scanner sc = new Scanner(System.in);
                    System.out.println("Enter array size");
                    int m = sc.nextInt();
                    int[] array = new int[m];
                    System.out.println("enter array elements");
                    for(int i=0; i<m; i++){
                        array[i] = sc.nextInt();
                    }
                    for(int i=0; i<m; i++){
                        System.out.print(array[i]+" ");
                    }
                    System.out.println();
                    int evencount = 0;
                     int oddcount = 0;
                    for(int i=0; i<m; i++){
                        if(array[i]%2==0){
                    evencount++;
                        }else {
                            oddcount++;
                        }
                    }
                    System.out.println("even count" + " "+evencount);
                    System.out.println("odd count" + " "+oddcount);

                }
            }
            
        




//Search an element    Take a number from the user and check whether it exists in the array.
 public class practice{
                    public static void main(String[] args) {
                        Scanner sc = new Scanner(System.in);
                        System.out.println("Enter a number");
                        int a = sc.nextInt();
                        System.out.println("Enter a size");
                        int m = sc.nextInt();
                        int[] array = new int[m];
                        System.out.println("enter elements");
                        for(int i=0; i<m; i++){
                            array[i] = sc.nextInt();
                        }
                         for(int i=0; i<m; i++){
                            System.out.print(array[i]+" ");
                        }
                        System.err.println();

                        boolean found = false;
                        for(int i=0; i<m; i++){

                        if(a==array[i]){
                         found = true;
                         break;
                        }
                    }
                    if(found){
                        System.out.println(a+" present in array");
                    }else{
                        System.out.println(a+" not present in array");
                    }

                    }
                }




//Print elements at even indexes
 public class practice{
                    public static void main(String[] args) {
                        Scanner sc = new Scanner(System.in);
                        System.out.println("Enter a number");
                        int a = sc.nextInt();
                       int[] array = new int[a];
                       System.out.println("Enter elements");
                       for (int i = 0; i < a; i++) {
                           array[i] = sc.nextInt();
                       }
                         for (int i =0; i<a; i++) {
                           System.out.print(array[i]+" ");
                       }
System.out.println();

                        for (int i =0; i<a; i++){
                            if(i%2==0){
                          System.out.print(array[i]+" ");
                            }
                        }
                        System.out.println();
                    }
                }





// find largest and smallest element and second largest , second smallest element in array
 public class practice{
                    public static void main(String[] args) {
                        Scanner sc = new Scanner(System.in);
                        System.out.println("Enter a number");
                        int a = sc.nextInt();
                       int[] array = new int[a];
                       System.out.println("Enter elements");
                       for (int i = 0; i < a; i++) {
                           array[i] = sc.nextInt();
                       }
                         for (int i =0; i<a; i++) {
                           System.out.print(array[i]+" ");
                       }
System.out.println();

int largest = array[0];
int smallest = array[0];

                        for (int i =0; i<a; i++){
                          if(array[i]>largest-1){
                          largest = array[i];
                          }else if(array[i]<smallest){
                           smallest = array[i];
                          }
                        }
                        System.out.println(largest);
                        System.out.println(smallest);
                        
                        int secondLargest = Integer.MIN_VALUE;
                        int secondSmallest = Integer.MAX_VALUE;

                        for(int i=0; i<array.length; i++){
                            if(array[i]>secondLargest && array[i]!=largest){
                                secondLargest = array[i];
                            }
                             if (array[i]< secondSmallest && array[i]!= smallest){
                                      secondSmallest = array[i];
                            }
                        }
                         System.out.println(secondLargest);
                        System.out.println(secondSmallest);
                    }
                }





 //Take two Strings and check whether they are equal.
                                import java.util.Scanner;
                                public class practice{
                                    public static void checkTwoStrings(String word1, String word2){
                                      System.out.println(word1.equals(word2));
                                    }
                                    public static void main(String[] args) {
                                        Scanner sc = new Scanner(System.in);
                                        System.out.println("enter words");
                                        String word1 = sc.next();
                                        String word2 = sc.next();
                                        checkTwoStrings(word1, word2);
                                     }
                                }



//Create a method to check even/odd length
                                        import java.util.Scanner;
                                        public class practice{
                                            public static void checkEvenOddLength(String m){
                                               
                                                if(m.length()%2 !=0){
                                                    System.out.println("odd");
                                                } else {
                                                    System.out.println("even");
                                                }
                                                    
                                                
                                            }
                                            public static void main(String[] args) {
                                                Scanner sc = new Scanner(System.in);
                                                System.out.println("Enter String");
                                                String m = sc.next();
                                                checkEvenOddLength(m);
                                            }
                                        }









//Count a particular character

//Take a String and a character.

//String = banana
//Character = a
//Output:
//a occurs 3 times

                       import java.util.Scanner;
                                        public class practice{
                                            public static void stringCharacter(String name, char target ) {
                                                Scanner sc = new Scanner(System.in);
                                                int count = 0;
                                                for(int i=0; i<name.length(); i++){
                                                if(name.charAt(i)==target){
                                                    count++;
                                                }
                                                }
                                                System.out.println(name);
                                                System.out.println(target+" "+"occurs"+" "+count);
                                            }
                                            public static void main(String[] args) {
                                                Scanner sc = new Scanner(System.in);
                                                System.out.println("Enter name");
                                                String name = sc.next();
                                                 System.out.println("Enter character");
                                                 char target = sc.next().charAt(0);
                                                 stringCharacter(name, target);
                                            }
                                        }





//count spaces

import java.util.Scanner;
                                            public class practice{
                                                public static void countGap(String Sentence){
                                                    int count = 0;
                                                    for(int i=0; i<Sentence.length(); i++){
                                                       if(Sentence.charAt(i)==' '){
                                                         count++;
                                                       }
                                                    }
                                                    System.out.println("total gap: "+count);
                                                }
                                                public static void main(String[] args) {
                                                    Scanner sc = new Scanner(System.in);
                                                    System.out.println("Enter a sentence");
                                                    String Sentence = sc.nextLine();
                                                          countGap(Sentence);

                                                }
                                            }



 //find dublicate number inside array

import java.util.Scanner;

public class practice{
    public static void duplicateNumber(int[] array, int m){
        Scanner sc = new Scanner(System.in);
        for(int i=0; i<m; i++){
           for(int j=i+1; j<m; j++){
            if(array[i]==array[j]){
                System.out.print(array[i]+" duplicate number");
            }
           }
        }

    }
                                                    public static void main(String[] args) {
                                                        Scanner sc = new Scanner(System.in);
                                                        System.out.println("enter array size");
                                                        int m = sc.nextInt();
                                                        int[] array = new int[m];
                                                       System.out.println("enter array elements");
                                                       for(int i=0; i<array.length; i++){
                                                        array[i] = sc.nextInt();
                                                        
                                                       }
                                                       duplicateNumber(array, m);
                                                    }
                                                }








                                           //2D array
import java.util.Scanner;
public class practice{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows and coloumns");
        int row = sc.nextInt();
        int coloumn = sc.nextInt();
        int[][] arrays = new int[row][coloumn];
        System.out.println("Enter array elements");
        for(int i=0; i<row; i++){
            for(int j=0; j<coloumn; j++){
                arrays[i][j] = sc.nextInt();
            }
        }
        //print array
        for(int i=0; i<row; i++){
            for(int j=0; j<coloumn; j++){
                System.out.print(arrays[i][j]+" ");
            }
              System.out.println();
        }
        

    }
}





//Find the sum of all elements
import java.util.Scanner;
public class practice{
    public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter row and coloumn");
int row = sc.nextInt();
int coloumn = sc.nextInt();
int sum = 0;
int[][] array = new int[row][coloumn];
//taking input from the user
 for(int i=0; i<row; i++){
    for(int j=0; j<coloumn; j++){
    array[i][j] = sc.nextInt();
    }
 }
 //print array
 for(int i=0; i<row; i++){
    for(int j=0; j<coloumn; j++){
        System.out.print(array[i][j]+" ");
    }
    System.out.println();
 }
 //add elements
 for(int i=0; i<row; i++){
    for(int j=0; j<coloumn; j++){
        sum = sum+array[i][j];
    }
 }
 System.out.println(sum);
    }
}






 //count vowels and consonants

    import java.util.Scanner;
    public class practice{
        public static void checkVowels(String Name){
            int count = 0;
            int count2 = 0;
            Name = Name.toLowerCase();
            for(int i=0; i<Name.length(); i++){
                char ch = Name.charAt(i);
            if(ch=='a' || ch =='e' || ch=='i' || ch=='o' || ch=='u'){
count++;
            } else if(ch >='a' && ch<='z'){
                count2++;
            }
        }
        System.out.println("vowels"+count);
        System.out.println("consonants"+count2);
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter string");
            String Name = sc.next();
            checkVowels(Name);

        }
    }





    //find the smallest element in array
    import java.util.Scanner;
 public class practice{
 public static void smallestElement(int array[],int m){
 //print array
 for(int i=0; i<array.length; i++){
    System.out.print(array[i]+" ");
 }
 System.out.println();

 int smallest = array[0];
 for(int i=1; i<array.length; i++){
    if(array[i]<smallest){
        smallest = array[i];
    }
 }
 System.out.println("smallest element is: "+smallest);
 }
 public static void main(String[] args){
 Scanner sc = new Scanner(System.in);
 System.out.println("enter array size");
 int m = sc.nextInt();
 int[] array = new int[m];
 System.out.println("Enter elements");
 for(int i=0; i<array.length; i++){
 array[i] = sc.nextInt();
 }
smallestElement(array, m);

 }
 }




//Reverse a number 
 import java.util.Scanner;
 public class practice{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Numbers");
        int numbers = sc.nextInt();
        System.out.println(numbers);
        // reverse
        int reverse = 0;
        while(numbers>0){
            int digit = numbers % 10;
            reverse = reverse * 10 + digit;
            numbers = numbers / 10;
        }
        System.out.println("Reverse: "+reverse);
    }
 }




 //merge two arrays
    import java.util.Scanner;
    public class practice{
        public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);   
         System.out.println("enter array size 1");
         int size1 = sc.nextInt();
          System.out.println("enter array size 2");
         int size2 = sc.nextInt();
          int[] array = new int[size1];
          int[]arrray = new int[size2];
          System.out.println("enter array elements");
          for(int i=0; i<array.length; i++){
             array[i] = sc.nextInt();
          }
           System.out.println("enter array2 elements");
          for(int i=0; i<arrray.length; i++){
             arrray[i] = sc.nextInt();
          }

          //ptint array 
          for(int i=0; i<array.length; i++){
            System.out.print(array[i]);
          }
           for(int i=0; i<arrray.length; i++){
            System.out.print(arrray[i]);
          }
        }
    }



 //reverse string 
        import java.util.Scanner;
        public class pracice{
            public static void main(String[] args){
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter string");
                String anything = sc.nextLine();
                for(int i=anything.length()-1; i>0; i--){
                    System.out.print(anything.charAt(i));
                }
            }
        }

 //max of three number
            public class practice{
                public static void main(String[] args) {
                   
                    int a = 44;
                    int b = 49;
                    int c = 99;
                   if(a>b){
                    System.out.println("a is max number");
                   }else if(b>c){
                    System.out.println("b is max number");
                   }else if(a>c){
                    System.out.println("a is max number");
                   }else{
                    System.out.println("c is max number");
                   }
                }
            }




                //fibbonaci series
                public class practice{
                    public static void main(String[] args) {
                        int a = 0;
                        int b=1;
                        for (int i = 0; i < 10; i++) {
                         int c = a + b;
                         a=b;
                         b=c;
                         System.out.print(c+" ");
                        }
                       
                    }
                    }




  //prime number
                    import java.util.Scanner;
                    public class practice{
                        public static void main(String[] args) {
                            Scanner sc = new Scanner(System.in);
                            int n = sc.nextInt();
                            for(int i=0; i<n; i++){
                            int t = sc.nextInt();
                            int count = 0;
                            
                            for(int j=1; j<=t; j++){
                                if(t%j==0){
                                    count++;
                                }
                            }
                            if(count==2){
                                System.out.println("prime number");
                            }else{
                                System.out.println("not a prime number");
                            }
                        }
                        }
                    }



 //Count the digits in a given number
                            import java.util.Scanner;
                            public class practice{
                                public static void countdigits(int count, int i){
                                    System.out.println("total digit: "+count);
                                }
                                public static void main(String[] args) {
                                    Scanner sc = new Scanner(System.in);
                                    System.out.println("Enter a number");
                                    int number = sc.nextInt();
                                    int count = 0;
                                    int i = 0;
                                    while(0<number){
                                        count++;
                                        number = number/10;
                                    }
                                    countdigits(count, i);
                                   
                                }
                            }





//Inverse Number

import java.util.Scanner;

public class practice{
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number");
    int number = sc.nextInt();
 int temp = number;
 int totaldigit = 0;
 while(temp != 0){
  totaldigit++;
  temp = temp/10;
 }
 
    int inverse = 0;
    int originalPosition = totaldigit;

    while(number != 0){
        int originalDigit = number % 10;
        int inverseDigit = originalPosition;
        int inversePosition = originalDigit;
        inverse = inverse + inverseDigit*(int)Math.pow(10 ,totaldigit-inversePosition);
        number = number/10;
        originalPosition++;
    }
    System.out.println(inverse);
}
}







// frequency of a digit


            import java.util.Scanner;
            public class practice{
                public static int fre(int number, int d){
                        int count = 0;
                         

                        while(number > 0){
                            int digit = number % 10;
                            number = number / 10;

                            if(digit == d){
                             count++;
                            }
                        }
                        return count;
                    } 
            
                public static void main(String[] args) {
                    Scanner Sc = new Scanner(System.in);
                    System.out.println("ENter a number");
                   int number = Sc.nextInt();
                   int d = Sc.nextInt();

                    System.out.println(fre(number, d));
                }
            }








                // find the sum of all digit number
                import java.util.Scanner;
                public class practice{
                    public static int sum(int number){
                        int total = 0;
                     while(number>0){
                        int digit = number%10;
                        number = number/10;
                         total = total + digit;
                     }
                     return total;
                    }
                    public static void main(String[] args){
                        Scanner sc = new Scanner(System.in);
                        System.out.println("enter a number");
                        int number = sc.nextInt();
                        System.out.println(sum(number));
                    }
                }




 //find largest digit

                    import java.util.Scanner;
                    public class practice{
                        public static int largest(int number){
                            int count = 0;
                            while(number>0){
                                int digit = number%10;
                                number = number/10;
                                if(digit>count){
                                    count = digit;
                                }
                            }
                            return count;
                        }
                        public static void main(String[] args){
                            Scanner sc = new Scanner(System.in);
                            System.out.println("Enter a number");
                            int number = sc.nextInt();
                            System.out.println("largest digit is : "+largest(number));
                        }
                    }





//reverse a number
                        import java.util.Scanner;
                        public class practice{
                            public static void reverse(int number){
                               int r = 0;
                               while(number>0){
                            int digit = number%10;
                            r = r*10+digit;
                            number = number/10;
                               }
                            }
                            public static void main(String[] args){
                        Scanner sc = new Scanner(System.in);
                        System.out.println("Enter a number");
                        int number = sc.nextInt();
                        reverse(number);
                            }
                        }



// conversion
                            import java.util.Scanner;
                            public class practice{
                                public static int conversion(int number, int base){
                                int count = 0;
                                int multiplier = 1;
                                while(number>0){
                                    int digit = number%base;
                                    count = count+digit*multiplier;
                                    multiplier = 10*multiplier;
                                    number = number/base;
                                    
                                }
                                return count;
                            }
                                public static void main(String[] args){
                                    Scanner sc = new Scanner(System.in);
                                    System.out.println("Enter a number");
                                   
                                    int number = sc.nextInt();

                                     System.out.println("Enter a base");
                                      int base = sc.nextInt();
                                      System.out.println("converion of number is: "+conversion(number, base));
                                }
                            }



 //Anybase to decimal/anybase                               

import java.util.Scanner;
public class practice{
    public static int conversion(int number, int base){
        int count = 0;
        int multiplier = 1;
        while(number>0){
            int digit = number%10;
            number = number/10;
            count = count+digit*multiplier;
            multiplier = base*multiplier;
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int number = sc.nextInt();
        System.out.println("Enter a base");
        int base = sc.nextInt();
        System.out.println(conversion(number, base));
    }
}




//find index 
    public class practice{
        public static void main(String[] args) {
            int[] array = new int[6];
            array[0] = 15;
            array[1] = 20;
            array[2] = 30;
            array[3] = 10;
            array[5] = 8;
            int idx = -1;
            for(int i=0; i<array.length; i++){
                if(array[i] == 10){
            idx = i;
            break;
                }
            }
            System.out.println(idx);
        }
    }



//Second largest element

import java.util.Scanner;

public class practice{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size");
        int size = sc.nextInt();
        System.out.println("enter array elements");
        int[] array = new int[size];
        for(int i=0; i<array.length; i++){
        array[i] = sc.nextInt();
        }
        //print array elemen
      for(int i=0; i<array.length; i++){
        System.out.print(array[i]+" ");
        
      }
     System.out.println();
      //bublle sort
      for(int i=0; i<array.length-1; i++){
        for(int j=0; j<array.length-i-1; j++){
            if(array[j]>array[j+1]){
                int temp = array[j];
                array[j] = array[j+1];
                array[j+1] = temp;
            }
        }
      }
      //print sorted array
      for(int i=0; i<array.length; i++){
        System.out.print(array[i]+" ");
      }
System.out.println();
//find second largest element
int largest = array[size-1];
int secondLargest = 0;
boolean found = false;
for(int i=size-2; i>=0; i--){
    if(array[i] != largest){
     secondLargest = array[i];
     found = true;
    }
}
if(found){
    System.out.println(secondLargest);
}else{
    System.out.println("no distnct element");
}

    }
}        



 //Swapping array[0] with array[2]

import java.util.Scanner;

public class practice{
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a size");
            int size = sc.nextInt();
            System.out.println("Enter a elements");
            int[] array = new int[size];
            for(int i=0; i<array.length; i++){
                array[i] = sc.nextInt();
            }
            for(int i=0; i<array.length; i++){
                System.out.print(array[i]+" ");
            }
            System.out.println();
            //swapping
            int temp = array[0];
            array[0] = array[2];
            array[2] = temp;

            for(int i=0; i<array.length; i++){
                System.out.print(array[i]+" ");
            }
            System.out.println();
        }
    }




//Write code to swap the last two elements.

import java.util.Scanner;

public class practice{
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a size");
            int size = sc.nextInt();
            System.out.println("Enter a elements");
            int[] array = new int[size];
            for(int i=0; i<array.length; i++){
                array[i] = sc.nextInt();
            }
            for(int i=0; i<array.length; i++){
                System.out.print(array[i]+" ");
            }
            System.out.println();
            //swapping
            int temp = array[size-1];
            array[size-1] = array[size-2];
            array[size-2] = temp;

            for(int i=0; i<array.length; i++){
                System.out.print(array[i]+" ");
            }
            System.out.println();
        }
    }



//reverse array elements
public class practice{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a size");
        int size = sc.nextInt();
        System.out.println("enter array elements");
        int[] array = new int[size];
        for(int i=0; i<array.length; i++){
            array[i] = sc.nextInt();
        }
        //print array
        for(int i=0; i<array.length; i++){
            System.out.print(array[i]+" ");
        }
        System.out.println();
        //reverse array
        for(int i=array.length-1; i>=0; i--){
            System.out.print(array[i]+" ");
        }
        System.out.println();
    }
}        


//print only numbers
   import java.util.Scanner;
   public class practice{
   public static void main(String[] args) {
   Scanner sc = new Scanner(System.in);
   System.out.println("enter a size");
   int size = sc.nextInt();
   System.out.println("enter array elements");
   int[] array = new int[size];
   for(int i=0; i<array.length; i++){
    array[i] = sc.nextInt();
   }  
   //print array
   for(int i=0; i<array.length; i++){
   if(array[i]%2==0){
    System.out.print(array[i]+" ");
   }
   } 
   System.out.println();

    }
   }     


//2d array elements sum
import java.util.Scanner;

public class practice{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a array size");
        int size1 = sc.nextInt();
        int size2 = sc.nextInt();
        int[][] array = new int[size1][size2];
        System.out.println("Enter arrrrray elements");
        for(int i=0; i<size1; i++){
            for(int j=0; j<size2; j++){
                array[i][j] = sc.nextInt();
            }
        }
        //print array
        for(int i=0; i<size1; i++){
        for(int j=0; j<size2; j++){
            System.out.print(array[i][j]+" ");
        }    
        System.out.println();
        }

    //sum of elements
    int sum = 0;
    for(int i=0; i<size1; i++){
    for(int j=0; j<size2; j++){
        sum = sum+array[i][j];
    }
    }

    System.out.println("total: "+sum);
       
    }
    }


  //sum of each row elements separetly

        import java.util.Scanner;

public class practice{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a array size");
        int size1 = sc.nextInt();
        int size2 = sc.nextInt();
        int[][] array = new int[size1][size2];
        System.out.println("Enter arrrrray elements");
        for(int i=0; i<size1; i++){
            for(int j=0; j<size2; j++){
                array[i][j] = sc.nextInt();
            }
        }
        //print array
        for(int i=0; i<size1; i++){
        for(int j=0; j<size2; j++){
            System.out.print(array[i][j]+" ");
        }    
        System.out.println();
        }
    //sum of each row 
    for(int i=0; i<size1; i++){
   int sum = 0;
    for(int j=0; j<size2; j++){
        sum = sum+array[i][j];
    }
     System.out.println("ROW: "+(i+1)+"total: "+sum);
    }
    }
    }


   //largest elements 

        import java.util.Scanner;

public class practice{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a array size");
        int size1 = sc.nextInt();
        int size2 = sc.nextInt();
        int[][] array = new int[size1][size2];
        System.out.println("Enter arrrrray elements");
        for(int i=0; i<size1; i++){
            for(int j=0; j<size2; j++){
                array[i][j] = sc.nextInt();
            }
        }
        //print array
        for(int i=0; i<size1; i++){
        for(int j=0; j<size2; j++){
            System.out.print(array[i][j]+" ");
        }    
        System.out.println();
        }
    //find largest element
    int largest = array[0][0];

    for(int i=0; i<size1; i++){
    for(int j=0; j<size2; j++){
        if(array[i][j]>largest){
            largest = array[i][j];
        }
    }
    }
    System.out.println("largest element: "+largest);  
    }
    }



 //Diagonal elemets sum

        import java.util.Scanner;

public class practice{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a array size");
        int size1 = sc.nextInt();
        int size2 = sc.nextInt();
        int[][] array = new int[size1][size2];
        System.out.println("Enter arrrrray elements");
        for(int i=0; i<size1; i++){
            for(int j=0; j<size2; j++){
                array[i][j] = sc.nextInt();
            }
        }
        //print array
        for(int i=0; i<size1; i++){
        for(int j=0; j<size2; j++){
            System.out.print(array[i][j]+" ");
        }    
        System.out.println();
        }
    //find sum of diagonal elements
    int sum = 0;
    for(int i=0; i<size1; i++){
    sum = sum+array[i][i];
    }
    System.out.println("Diagonal element sum: "+sum);  
    }
    }


// //transpose array
import java.util.Scanner;
public class practice{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENter a size");
        int size1 = sc.nextInt();
        int size2 = sc.nextInt();
        int[][] array = new int[size1][size2];
        System.out.println("Enter array elements");
        for(int i=0; i<size1; i++){
            for(int j=0; j<size2; j++){
                array[i][j] = sc.nextInt();
            }
        }
        //print
        for(int i=0; i<size1; i++){
            for(int j=0; j<size2; j++){
                System.out.print(array[i][j]+" ");
            }
            System.out.println();
        }
        //transpse
        for(int i=0; i<size2; i++){
            for(int j=0; j<size1; j++){
                
                System.out.print(array[j][i]+" ");
            }
            System.out.println();
        }

    }
}



//spiral matrix
import java.util.Scanner;
public class practice{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a size");
        int size1 = sc.nextInt();
        int size2 = sc.nextInt();
        int[][] array = new int[size1][size2];
        System.out.println("enter array elements");
        for(int i=0; i<size1; i++){
        for(int j=0; j<size2; j++){
            array[i][j] = sc.nextInt();
        }    
        }
        for(int i=0; i<size1; i++){
            for(int j=0; j<size2; j++){
                System.out.print(array[i][j]+" ");
            }
            System.out.println();
        }
//spiral 
int toprow = 0;
int bottomrow = size1-1;
int leftcol = 0; 
int rightcol = size2-1;
int total = 0;
while(total < size1*size2){
    //toprow- leftcol to rightcol
    for(int j=leftcol; j<=rightcol; j++){
        System.out.print(array[toprow][j]+" ");
        total++;
    }
    toprow++;
    //rightcol- toprow to bottomrow
for(int i=toprow; i<=bottomrow; i++){
    System.out.print(array[i][rightcol]+" ");
    total++;
}
rightcol--;
    //bottomrow- rightcol to leftcol
for(int j=rightcol; j>=leftcol; j--){
    System.out.print(array[bottomrow][j]+" ");
    total++;
}
bottomrow--;
    //leftcol- bottomrow to toprow
for(int i=bottomrow; i>=toprow; i--){
    System.out.print(array[i][leftcol]+" ");
    total++;
}    
leftcol++;
}

    }
}



//oop concept
//create class
class pen{
    String color;
    String type;
    //method
    public void write() {
        System.out.println("empty");
    }
    public void printcolor(){
        System.out.println(this.color);
        System.out.println(this.type);
    }
}
public class practice{
    public static void main(String[] args){
//create object
pen pen1 = new pen();
pen1.color = "blue";
pen1.type = "ball pen";
pen1.printcolor();
    }

}


//Create a Student class with name, age and roll number. Print all details.
class student{
String name;
int age;
int rollno;
//method 
public void displaydetails(){
System.out.println("Name: "+this.name);
System.out.println("Age: "+this.age);
System.out.println("Roll no: "+this.rollno);
}
}
public class practice{
    public static void main(String[] args){
//create object
student student1 = new student();
student1.name = "Abhishek";
student1.age = 20;
student1.rollno = 12;
student1.displaydetails();
    }
}



//Create a Car class with brand, color and price. Create two objects.
class Car{
String brand;
String color;
int price;
//method 
public void displayCarDetails(){
    System.out.println("Brand: "+this.brand);
    System.out.println("Colour: "+this.color);
    System.out.println("Price: "+this.price);
}
}
public class practice{
    public static void main(String[] args){
//create object
Car car1 = new Car();
car1.brand = "Maruti";
car1.color = "Grey";
car1.price = 500000;
 Car car2 = new Car();
 car2.brand = "Nexa";
 car2.color = "Navy Blue";
 car2.price = 1100000;
car1.displayCarDetails();
car2.displayCarDetails();

}
}



//Create a class Rectangle with:  - length  - breadth   Create a method calculateArea() that calculates and displays the area.

import java.util.Scanner;

class Rectangle{
    int length;
    int breadth;
    //method 
    public void calculateArea(){
        System.out.println("Length: "+this.length);
        System.out.println("Breadth: "+this.breadth);
        System.out.println("Area of Rectangle is: "+ length*breadth);
    }
}
public class practice{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //object
        Rectangle shape = new Rectangle();
        System.out.println("Enter Length");
        shape.length = sc.nextInt();
          System.out.println("Enter Breadth");
        shape.breadth = sc.nextInt();

        shape.calculateArea();

    }
}




 //Create a class Calculator with: Two integer variables a and b.  A method add() to calculate their sum.   A method subtract() to calculate their difference.   A method multiply() to calculate their product.  Create an object and call all three methods.

import java.util.Scanner;

class Calculator{
int a;
int b;
//method 
public void add(){
    System.out.println("add: "+ (a+b));
}
public void subtract(){
    System.out.println("subtract: "+ (a-b));
}
public void multiiply(){
    System.out.println("multiply: " + (a*b));
}
    }
    public class practice{
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
//object
Calculator Number = new Calculator();
System.out.println("enter a digit");
Number.a = sc.nextInt();
System.out.println("enter a digit");
Number.b = sc.nextInt();
Number.add();
Number.subtract();
Number.multiiply();
        }
    }


  //Bank Account 
import java.util.Scanner;
    class BankAcount{
String accountHolder;
int balance;
//method 
//deposit
public void deposit(int amount){
balance = balance + amount;
System.out.println(amount);
}
//withdrawl
public void withdraw(int amount){
   if(amount<= balance){
    balance = balance-amount;
    System.out.println(amount);
   } else {
    System.out.println("insufficient balance");
   }

   }
//displayBalance
public void displayBalance(){
    System.out.println("total Balance is: "+this.balance);
}
//checkBalance
public void checkBalance(){
    if(balance<1000){
        System.out.println("Low Balance");
    }else {
        System.out.println("Good balance");
    }
}

    }
    public class practice{
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
//object
BankAcount owner = new BankAcount();
System.out.println("enter name");
owner.accountHolder = sc.nextLine();
System.out.println("Enter balance");
owner.balance = sc.nextInt();
System.out.println("Enter deposit amount");
int depositAmount = sc.nextInt();
owner.deposit(depositAmount);
System.out.println("Enter withdrawl amount");
int withdrawAmount = sc.nextInt();
owner.withdraw(withdrawAmount);
owner.displayBalance();
owner.checkBalance();

        }
    }

//constructor
class Studenet{
    String name;
    int rollNo;
    int marks;
    //parameterized constructor
    Studenet(String n, int r, int m){
        name = n;
        rollNo = r;
        marks = m;
       
    }
     public void display(){
            System.out.println("Name: "+name);
            System.out.println("Roll No.: "+rollNo);
            System.out.println("marks: "+ marks);
        }
}
public class practice{
    public static void main(String[] args){
        //object
        Studenet details = new Studenet("Abhishek", 12, 33);
        details.display();
    }
}




//
class Variables{
    int length;
    int breadth;
    Variables(int L, int B){
length = L;
breadth = B;
    }
    void calculateArea(){
        System.out.println("Area is: "+(length*breadth));
    }
}
public class practice{    
public static void main(String[] args){
//object
Variables s1 = new Variables(87, 3);

Variables s2 = new Variables(4, 2);
s1.calculateArea();
s2.calculateArea();
}
} 


//
class Constructor{
    String Name;
    int Salary; 
    int id;
Constructor(String N, int S, int ID){
    this.Name = N;
    this.Salary = S;
    this.id = ID;
}
void displayDetails(){
   System.out.println("Employe Name: "+ Name);
      System.out.println("Employe Salary: "+ Salary);
         System.out.println("Employr ID: "+ id);

}
}
class practice{
  public static void main(String[] args){
        //object
    Constructor p1 = new Constructor("doremon", 2000000, 69);
   
    Constructor p2 = new Constructor("nobita", 500000, 96); 
   
    p1.displayDetails();
    p2.displayDetails();
    }
}


 //Constructor overloading
 class Book{
    String BookName;
    String Author;
    int Price;
    Book(){
        this.BookName = "Shinchan";
        this.Author = "AVI";
        this.Price = 200;
    }
    Book(String B, String A){
         this.BookName = B;
         this.Author = A;
    }
    Book(String B, String A, int P){
 this.BookName = B;
this.Author = A;
 this.Price = P;
    }
 //method
 public void displayDetails(){
    System.out.println("Book Name: "+ BookName);
    System.out.println("Author: "+ Author);
    System.out.println("Price: "+ Price);
 }
 
}
 public class practice{
    public static void main(String[] args){
        Book s1 = new Book();
        Book s2 = new Book("Doremon", "Avi");
        Book s3 = new Book("OGGY", "Cockroach", 300);
s1.displayDetails();
s2.displayDetails();
s3.displayDetails();
    }
 }   


//inheritance
class Person{
    String Name;
    int Age;
    public void displayPerson(){
        System.out.println("Name: "+Name);
          System.out.println("Age: "+Age);
    }
}
class Student extends Person{
int RollNo;
public void displayStudent(){
    System.out.println("Roll No.: "+RollNo);
}
}
public class practice{
    public static void main(String[] args){
//object
Student s1 = new Student();
s1.Name = "Arav";
s1.Age = 19;
s1.RollNo = 22;
s1.displayPerson();
s1.displayStudent();
    }
}


//multilevel inheritance
class Animal{
public void sound(){
    System.out.println();
}
}   
class Dog extends Animal{
public void eat(){
    System.out.println();
}
} 
class Puppy extends Dog{
public void baby(){
    System.out.println();
}
}
public class practice{
    public static void main(String[] args){
        //object
        Puppy s1 = new Puppy();
        s1.sound();
        s1.eat();
        s1.baby();
    }
}


//copy constructor Question
  class Student{
    String Name;
    int Age;
    int RollNo;
//constructor
Student(String N, int A, int RN){
    this.Name = N;
    this.Age = A;
    this.RollNo = RN;

}
Student(Student avi){
    this.Name = avi.Name;
    this.Age = avi.Age;
    this.RollNo = avi.RollNo;
}
//method
public void display(){
    System.out.println("Name: "+Name);
    System.out.println("Age: "+Age);
    System.out.println("Roll No: "+RollNo);
}

  }  
public class practice{
    public static void main(String[] args){
    //object    
        Student s1 = new Student("Arav", 19, 8);
        Student s2 = new Student(s1);
        s1.display();
        s2.display();
    }
}

//copy constructor question
class Book{
    String BookName;
    String Author;
    int Price;
    //parameterized constructor
    Book(String BN, String A, int P){
this.BookName = BN;
this.Author = A;
this.Price = P;
    }
//copy constructor
Book(Book copy){
    this.BookName = copy.BookName;
    this.Author = copy.Author;
    this.Price = copy.Price;

}
//method
public void display(){
    System.out.println("Book Name: "+BookName);
    System.out.println("Author Name: "+Author);
    System.out.println("Price: "+ Price);
}

}    
public class practice{
    public static void main(String[] args){
//object
Book b1 = new Book("Shinchan", "Arav", 200);
Book b2 = new Book(b1);
Book b3 = new Book(b2); 
b1.display();
b2.display();
b3.display();
    }
}

  //Single inheritance
    class Animal{
public void eat(){
    System.out.println("Animal is eating");
}
    }
class Dog extends Animal{
    void bark(){
        System.out.println("Dog is Barking");
    }
}    
public class practice{
    public static void main(String[] args){
        //object
    Dog d = new Dog();    
    d.eat();
    d.bark();
    }
}

//Hierarchical inheritance
class Vehicle{
void start(){
System.out.println("Engine Starts");
}
}  
class Car extends Vehicle{
    void drive(){
System.out.println("Driving a Car");
    }
}  
class Bike extends Vehicle{
    void ride(){
System.out.println("Riding a Bike");
    }
}
public class practice{
    public static void main(String[] args){
        //object
    Car c = new Car();
    Bike b = new Bike();
    c.start();
    c.drive();
    b.start();
    b.ride();
    
    }
}

// compile time Polymorphism Question
class Calculator{
    int a;
    int b; 
    int c;
    public void multiply(int a, int b){
System.out.println("Multiply: "+(a*b));
    }
    public void multiply(int a, int b, int c){
System.out.println("Multiply: "+(a*b*c));
    }
    public void multiply(double a, double b){
System.out.println("Multiply: "+(a*b));
    }
}
public class practice{
    public static void main(String[] args){
        //object
    Calculator c = new Calculator();
    
    c.multiply(20, 2);
    c.multiply(4,2);  
    c.multiply(3,1.4);      
    }
}

//Runtime POlymorphism
class Shape{
    void draw(){
        System.out.println("Drawing shape");
    }
}    
class Circle extends Shape{
    @Override
    void draw(){
System.out.println("Drawing circle");
    }
}
class Rctangle extends Shape{
    @Override
    void draw(){
        System.out.println("Drawng REctangle");
    }
}
public class practice{
    public static void main(String[] args){
    //object
    Shape s;
     s = new Circle();
     s.draw();
     s = new Rctangle();
     s.draw();    
    }
}


class Student{
    String Name;
    int RollNo;
    int Marks;
    void display(){
        System.out.println("Name: "+ Name);
         System.out.println("Roll No: "+ RollNo);
         System.out.println("Marks: "+Marks);
    }
}
public class practice{
    public static void main(String[] args) {
        //object
        Student s1 = new Student();
        s1.Name = "Avi";
        s1.RollNo = 2;
        s1.Marks = 23;
        s1.display();
    }
}


//Default constructor
class Employee{
    String Name;
    int Salary;
    int ID;

    Employee() {
        this.Name = "Abhishek";
        this.Salary = 89000;
        this.ID = 88;
    }
    void details(){
        System.out.println("NAME: "+Name);
         System.out.println("Salary: "+Salary);
          System.out.println("ID: "+ID);
    }
    
}
class practice{
    public static void main(String[] args) {
        Employee s1 = new Employee();
        s1.details();
    }
}



//parameterized constructor
class Mobile{
    String brand;
int price;
int ram;

 Mobile(String b, int p, int r) {
    this.brand = b;
    this.price = p;
    this.ram = r;
    }
public void display(){
    System.out.println("BRAND: "+brand);
    System.out.println("PRICE: "+price);
    System.out.println("RAM: "+ram);
}
}
public class practice{
    public static void main(String[] args) {
        Mobile s1 = new Mobile("POCO", 10000, 4);
        Mobile s2 = new Mobile("iphone", 5000, 4);
s1.display();
s2.display();
    }
}



//in c# languange
using System;
class Student{
public string Name;
public int RollNo;
public int Marks;	
	public void display(){
	Console.WriteLine("Name: "+Name);
	Console.WriteLine("Roll no: "+RollNo);
		Console.WriteLine("Marks: "+Marks);
	}
}
public class program{
public static void Main(string[] args){
Student s1 = new Student();
s1.Name="Abhishek";
s1.RollNo = 12;
s1.Marks = 23;
	s1.display();
Student s2 = new Student();	
	s2.Name="Abhishek";
s2.RollNo = 12;
s2.Marks = 23;
	s2.display();
}
}
