class MoveZer0{

    public static void main(String[] args){

        int[] stock={0, 14, 0, 28, 9, 0, 35};

        int read=0;
        int write=0;
        int temp;

        while(read<stock.length){

            if(stock[read]==0){
                read++;
            }else{
                temp=stock[read];
                stock[read]=stock[write];
                stock[write]=temp;

                read++;
                write++;
            }
        }

        for(int i=0;i< stock.length;i++){
            System.out.print(stock[i]+" ");
        }

    }
}