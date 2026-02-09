public class lowest {
     public static void main(String[] args) {
        
        int arr[]={52,13,92,34,41,12,7,6};
        int lowest=arr[0];
        for(int i=0;i<arr.length;i++){
            if(lowest>arr[i]){
                lowest=arr[i];
            }
        }
        System.out.println("The lowSest score of the Rohith Sharma is:"+lowest);
    }
}
