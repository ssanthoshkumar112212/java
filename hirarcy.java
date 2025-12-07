public class hirarcy {
    static class zoo {
        void explore()
        {
            System.out.println("welcome to zoo");
        }
    }
    static class aquaticanimals extends zoo
    {
        void fish()
        {
            System.out.println("swimming");
        }
        void crockodial()
        {
            System.out.println("swimming");
        }
    }
    static class wildanimals extends zoo
    {
        void lion()
        {
            System.out.println("lion is walking");
        }
        void tiger()
        {
            System.out.println("tiger is running");
        }
    }
    public static void main(String[] args) {
        zoo z1=new zoo();
        aquaticanimals a1=new aquaticanimals();
        wildanimals w1=new wildanimals();
        z1.explore();
        a1.fish();
        w1.tiger();
        w1.explore();
    }
    
}

