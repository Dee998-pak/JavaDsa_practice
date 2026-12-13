package JavaPractice.FlowControl;

class VowelOrNot {
    public boolean isVowel(char ch) {
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {

            return true;
        } else {
            return false;
        }
    }
        public static void main (String[]args){

            VowelOrNot obj = new VowelOrNot();

            boolean result = obj.isVowel('a');

            System.out.println(result);
        }
    }