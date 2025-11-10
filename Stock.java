public class Stock {
    /* public static int Buysell(int numbers[]){
        int buyprice=Integer.MAX_VALUE;
        int maxprofit=0;
        for(int i=0; i<numbers.length; i++ ){
            if(buyprice<numbers[i]){
                int profit=(numbers[i]-buyprice);
                maxprofit=Math.max(maxprofit,profit);
            }else{
                buyprice=numbers[i];
            }
            
        }
        return maxprofit;
    }
    
    
    
    
    public static void main(String[] args) {
        int numbers[]={2,4,8,2,0};
        System.out.print(Buysell(numbers));
    }

    }*/ 
    
    public int stockBuySell(int arr[]) {
    
        int maxprofit=0;
        for(int i=1; i<arr.length; i++){
            if(arr[i]>arr[i-1]){
                maxprofit+=(arr[i]-arr[i-1]);
            }
        }
        return maxprofit;
    }










}

