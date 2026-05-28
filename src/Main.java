//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        System.out.println("ДЗ");
        System.out.println("Задача 1");
        byte a = 5;
        short b = 575;
        int c = 37628;
        long d = 3782698752L;
        float e = 7.56f;
        double f = 7.65682778;
        System.out.println("Значение переменной с типом byte равно " + a);
        System.out.println("Значение переменной с типом short равно " + b);
        System.out.println("Значение переменной с типом int равно " + c);
        System.out.println("Значение переменной с типом long равно " + d);
        System.out.println("Значение переменной с типом float равно " + e);
        System.out.println("Значение переменной с типом double равно " + f);

        System.out.println("Задача 2");
        float aa = 27.12f;
        long bb = 987678965549L;
        float cc = 2.786f;
        short dd = 569;
        short ee = -159;
        short ff = 27897;
        byte gg = 67;

        System.out.println("Задача 3");

        byte studentAtTeacherLP = 23;
        byte studentAtTeacherAS = 27;
        byte studentAtTeacherEA = 30;
        short totalSheetsOfPaper = 480;
        int sheetsOfOneStudent = totalSheetsOfPaper / (studentAtTeacherLP + studentAtTeacherAS +
                studentAtTeacherEA);
        System.out.println( "На каждого ученика рассчитано " + sheetsOfOneStudent + " листов бумаги");

        System.out.println("Задача 4");
        byte productionOfBottelsInTwoMinutes = 16;
        int productionOfBottelsInOneMinutes = productionOfBottelsInTwoMinutes / 2;
        int productionOfBottelsInTwentyMinutes = productionOfBottelsInOneMinutes * 20;
        System.out.println("За 20 минут машина произвела " + productionOfBottelsInTwentyMinutes + " штук бутылок");
        int productionOfBottelsInOneDay = productionOfBottelsInOneMinutes * 1440;
        System.out.println("За сутки машина произвела " + productionOfBottelsInOneDay + " штук бутылок");
        int productionOfBottelsInThreeDay = productionOfBottelsInOneDay * 3;
        System.out.println("За три дня машина произвела " + productionOfBottelsInThreeDay + " штук бутылок");
        int productionOfBottelsInOneMonth = productionOfBottelsInOneDay * 30;
        System.out.println("За месяц машина произвела " + productionOfBottelsInOneMonth + " штук бутылок");

        System.out.println("Задача 5");
        byte totalCansOfPaint = 120;
        byte forOneClassOfWhitePaint = 2;
        byte forOneClassOfBrownPaint = 4;
        int totalClasses = totalCansOfPaint / (forOneClassOfWhitePaint + forOneClassOfBrownPaint);
        int totalCansWhitePaint = totalClasses * forOneClassOfWhitePaint;
        int totalCansBrownPaint = totalClasses * forOneClassOfBrownPaint;
        System.out.println("В школе, где " + totalClasses + " классов, нужно " + totalCansWhitePaint +
                " банок белой краски и " + totalCansBrownPaint + " банок коричневой краски");

        System.out.println("Задача 6");
        byte weightOneBanana = 80;
        byte weightOneHundredMlMilk = 105;
        byte weightOneIceCreamBar = 100;
        byte weightOneEgge = 70;
        int totalWeightBananas = weightOneBanana * 5;
        int totalWeightMilk = weightOneHundredMlMilk * 2;
        int totalWeightIceCream = weightOneIceCreamBar * 2;
        int totalWeightEgges = weightOneEgge * 5;
        int weightSpotrlyBrekfast = totalWeightBananas + totalWeightMilk + totalWeightIceCream + totalWeightEgges;
        float weightSportlyBrekfastInKg = weightSpotrlyBrekfast / 1000f;
        System.out.println("Вес спортивного завтрака " + weightSpotrlyBrekfast + " грамм");
        System.out.println("Вес спортивного завтрака " + weightSportlyBrekfastInKg + " килограмм");











    }
}