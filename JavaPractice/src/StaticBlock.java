public class StaticBlock {

     static {
         System.out.println("static block !!1");
     }

      static class StaticClassM{
           public static void method(){
               System.out.println("static class !!1");
           }
     }

    public static void main(String[] args) {
        StaticBlock s = new StaticBlock();

//        StaticBlock.StaticClassM r = s.new StaticClassM();
//        r.method();
        StaticBlock.StaticClassM r = new StaticClassM();
        r.method();
        System.out.println("main method !!1");

    }
}
