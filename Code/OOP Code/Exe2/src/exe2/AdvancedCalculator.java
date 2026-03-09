package exe2;

//Muhammad Abdullah 73052
public class AdvancedCalculator extends Calculator {
    double multiply(){ //Muhammad Abdullah 73052
    return num1*num2;
    }
    double divide(){
        if(num2==0){ //Muhammad Abdullah 73052
            System.out.println("Cannot divide by zero");
        return 0; //Muhammad Abdullah 73052
        }
        return num1/num2;
    } //Muhammad Abdullah 73052
}
