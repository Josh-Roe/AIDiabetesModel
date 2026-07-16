public class TestAI {
    public static void main(String[] args) {
        try {
            System.out.println("Testing AI prediction...");
            String result = Main.RunAI(new String[]{"0", "25", "0", "0", "0", "24.91", "123", "91", "32"});
            System.out.println("Success! Prediction result: " + result);
            
            if (result != null && !result.trim().isEmpty()) {
                double risk = Double.parseDouble(result.trim()) * 100;
                System.out.println("Risk percentage: " + risk + "%");
            }
        } catch (Exception e) {
            System.err.println("Test failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
