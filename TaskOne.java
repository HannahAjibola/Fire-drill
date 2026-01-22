import java.util.Arrays;
import java.util.Scanner;
public class TaskOne{
static Scanner input = new Scanner(System.in);
public static void main(String[] args){
TaskTwo();
System.out.println(Arrays.toString(TaskThree()));
 int[] number = {1,2,3,4,5,6};

    System.out.print(Arrays.toString(TaskFour(number)));
        System.out.print(Arrays.toString(TaskFive(number)));
}

public static int[] taskOne(){
    int[] lengthOfScore = new  int[10];
    int num = 0;
    for(int count = 0; count < 10; count++){

        lengthOfScore[count] = num;
    }
return lengthOfScore;
}


public static void TaskTwo(){
    int[] lengthOfScore = new  int[10];
    for(int count = 0; count < 10; count++){
        System.out.print("Enter number:");
        int num = input.nextInt();
        lengthOfScore[count] = num;
    }
    for(int index = 0; index < lengthOfScore.length; index++){
        System.out.println(lengthOfScore[index]);
    }
}

public static int[] TaskThree(){
    int[] lengthOfScore = new  int[10];
    for(int count = 0; count < 10; count++){
        System.out.print("Enter number:");
        int num = input.nextInt();
        lengthOfScore[count] = num;
    }
return lengthOfScore;
}


public static int[] TaskFour(int[] num){
int [] even = new int [num.length / 2];
int rep = 0;
for(int count = 0; count < num.length; count++){
if(count % 2 != 0){
rep = num[count];
even[count / 2] = rep;
}

}
return even;
} 


public static int[] Taskfive(int[] num){
int [] odd = new int [num.length / 2];
int rep = 0;
for(int count = 0; count < num.length; count++){
if(count % 2 != 0){
rep = num[count];
}
odd[count / 2] = rep;
}
return odd;
}

public static int TaskSix(int[] num){
int [] even = new int [num.length / 2];
int rep = 0;
for(int count = 0; count < num.length; count++){
if(count % 2 != 0){
rep = num[count];
even[count / 2] = rep;
    }
}
    int evenTotal = 0;
for(int index = 0; index < even.length; index++){
    evenTotal += even[index]; 
}
return evenTotal;
} 

public static int TaskSeven(int[] num){
int [] odd = new int [num.length / 2];
int rep = 0;
for(int count = 0; count < num.length; count++){
if(count % 2 == 0){
rep = num[count];
odd[count / 2] = rep;
    }
}
    int oddTotal = 0;
for(int index = 0; index < odd.length; index++){
    oddTotal += odd[index]; 
}
return oddTotal;
} 

public static int TaskEight(int[] num){
int [] odd = new int [num.length / 2];
int rep = 0;
for(int count = 0; count < num.length; count++){
if(count % 2 == 0){
rep = num[count];
odd[count / 2] = rep;
    }
}
    int oddTotal = 0;
for(int index = 0; index < odd.length; index++){
    oddTotal += even[index]; 
}
int minimum = odd[0];
for(int counter = 0; counter < odd.length; counter++){
    if(minimum > odd[counter]){
        minimum = odd[counter];
}
}
return minimum;
} 

public static int TaskNine(int[] num){
int [] even = new int [num.length / 2];
int rep = 0;
for(int count = 0; count < num.length; count++){
if(count % 2 != 0){
rep = num[count];
even[count / 2] = rep;
    }
}
    int evenTotal = 0;
for(int index = 0; index < even.length; index++){
    evenTotal += even[index]; 
}
int minimum = even[0];
for(int counter = 0; counter < even.length; counter++){
    if(minimum > even[counter]){
        minimum = even[counter];
}
}
return minimum;
} 

public static int TaskTen(int[] num){
int [] odd = new int [num.length / 2];
int rep = 0;
for(int count = 0; count < num.length; count++){
if(count % 2 == 0){
rep = num[count];
odd[count / 2] = rep;
    }
}
    int oddTotal = 0;
for(int index = 0; index < odd.length; index++){
    oddTotal += odd[index]; 
}
int maximum = even[0];
for(int counter = 0; counter < odd.length; counter++){
    if(maximum < odd[counter]){
        maximum = odd[counter];
}
}
return maximum;
} 

public static int TaskEleven(int[] num){
int [] even = new int [num.length / 2];
int rep = 0;
for(int count = 0; count < num.length; count++){
if(count % 2 != 0){
rep = num[count];
even[count / 2] = rep;
    }
}
    int evenTotal = 0;
for(int index = 0; index < even.length; index++){
    evenTotal += even[index]; 
}
int maximum = even[0];
for(int counter = 0; counter < even.length; counter++){
    if(maximum < even[counter]){
        maximum = even[counter];
}
}
return maximum;
} 
}
