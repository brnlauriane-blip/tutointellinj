public class CastingDemo {

    public static void main(String[] args) {

        double theDoubleGradeAverage = 89.70;
        int theIntGradeAverage = (int) theDoubleGradeAverage;

        System.out.println("theDoubleGradeAverage=" + theDoubleGradeAverage);
        System.out.println("theIntGradeAverage=" + theIntGradeAverage);


        float theFloatDistance = 120.60f;
        byte theByteDistance = (byte) theFloatDistance;

        System.out.println("theFloatDistance=" + theFloatDistance);
        System.out.println("theByteDistance=" + theByteDistance);


        int theCharacterCode = 65;
        char theChar = (char) theCharacterCode;

        System.out.println("theCharacterCode=" + theCharacterCode);
        System.out.println("theChar=" + theChar);


        int count = Integer.parseInt("49");
        System.out.println("count=" + count);

    }
}
