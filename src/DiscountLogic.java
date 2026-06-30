public class DiscountLogic {
    public static void main(String[] args) {
        boolean hasEnginepart = false;
        boolean hasElectricalpart = false;
        double cartTotal = 0;
        double subTotal = 0;
        int count =0;

        if (count==0){
            System.out.println("Invalid. It can't be zero");
            return;
            if(int i=0;i>=3;i++){
                System.out.println("You have got 5% bulk discount");
                double bulkdiscount=subTotal*0.05;
                subTotal=subTotal - bulkdiscount;
        }
        while(hasEnginepart||hasElectricalpart){
            System.out.print("You have got 10% synergy discount");
            double synergydiscount = cartTotal*0.1;
            cartTotal=cartTotal - synergydiscount;

        }
    }
}
