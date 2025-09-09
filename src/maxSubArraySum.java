public class maxSubArraySum {
    public static void main(String[] args) {
        int num[]={2,4,6,8,10};
        System.out.println("Maximum Sub Array is : "+maxsubArray(num));

    }
    public static int maxsubArray(int num[]){
        int max=Integer.MIN_VALUE;
        int currmax=0;
        for(int i=0; i<num.length; i++){
            int start=i;
            for(int j=0; j<num.length; j++){
                int end=j;
                currmax=0;
                for(int k=start; k<=end; k++){
                    currmax=currmax+num[k];
                }
                System.out.println(currmax);
                if(max<currmax){
                    max=currmax;
                }
            }
        }
        return max;
    }
}
