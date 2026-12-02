package String Builder;
public class builder_vs_buffer_tc {
    
    public static void main(String[] args) {
        
        // StringTC();
        StringBuilderTC();
    }

    public static void StringBuilderTC() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 1000_0000; i++) {
            sb.append(i);
        }
    }

    public static void StringTC(){
        String s = "";

        for (int i = 0; i < 1000_0000; i++) {
            s = s+i;
        }
    }



}
