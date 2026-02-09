public class high {
    public static void main(String[] args) {
        int highest=0;
        int arr[]={52,13,92,34,41,12,7,6};
        for(int i=0;i<arr.length;i++){
            if(highest<arr[i]){
                highest=arr[i];
            }
        }
        System.out.println("The highest score of the Rohith Sharma is:"+highest);
    }
}
