public class Example{
    public static void main(String[] args){
        int arr1[]={10,20,30,40};
        int t=20;
        int r=70;
        for(int i=0;i<arr1.length;i++){
            if(arr1[i]==t){
                arr1[i]=r;
            }
            System.out.print(arr1[i]+" ");
        }
        
        /*int arr2[]={40,50,60};

        /*for(int i=0;i<arr1.length;i++){
            for(int j=0;j<arr2.length;j++){
            if(arr1[i]==arr2[j]){
                System.out.println(arr1[i]);
                break;
            }
        }
        /*for(int i=arr1.length-1;i>=0;i--){
            System.out.print(arr1[i]+" ");
        }
    }
        /*int merged[]=new int[arr1.length+arr2.length];
        for(int i=0;i<arr1.length;i++){
            merged[i]=arr1[i];
        }
            for(int i=0;i<arr2.length;i++){
               merged[arr1.length+i]=arr2[i];
            }
            System.out.println("Merged:");
            for(int i=0;i<merged.length;i++){
                System.out.print(merged[i]+" ");
            }
        }*/
}
    }
