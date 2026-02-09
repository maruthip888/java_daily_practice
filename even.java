public class even {
    public static void main(String[] args) {
        int numbers[]={01,20,23,04,53,10,20,30,40,50,60,7,0,80,90,100};
        int count=0;
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]%2==0){
                count++;
            }
        }
        System.out.println("the total number of even numbers are:" +count);
    }
}
