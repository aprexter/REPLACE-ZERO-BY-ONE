package Boolean;

public class bull {
    public static void thirdmeth(){
        int a[]={0,1,1,1,0,1,1,0,1,1,0};
        int n=a.length;
        int one=0,zero=0,count=0;
        int l=0,r=0;
        for(int i=0;i<n;i++){
            if(a[i]==0){
                r=0;
                l=0;
                if(i!=0){
                    for(int j=i-1;a[j]!=0;j--){
                        l++;
                    }
                }

                if(i!=n-1){
                    for(int k=i+1;a[k]!=0;k++){
                        r++;
                    }
                }
                //we can move the right traversel value to left for next zero since my right is same as my right friends left

                count=Integer.max(count,l+r+1);
                // which is same me as
                // count =l+r+1; and then
                // if(count>largest){largest=count;}
            }

        }
        System.out.println(count);
    }
  
    public static void main(String[] args) {
        int a[]={0,1,1,1,0,1,1,0,1,1,0};
        int n=a.length;
        int zero=0;
        int one=0;
        int sum=0;
        int lar=0;
        for(int i=0;i<n;i++){

            for(int j=i;j<n  ;j++){

                if((a[j]!=0 && zero<=1)  || (a[j]==0 && zero<1)){
                    one++;

                } else if(zero==2){
                    break;
                }
                if(a[j]==0){
                    zero=zero+1;
                }

            }
            if(one > lar){
                lar=one;
            }
            zero=0;
            one=0;

        }
        System.out.println(lar);
        thirdmeth();
    }
}
