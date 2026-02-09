package lesson2.hm;

public class Main {
    public static void main(String[] args) {
        // //Вы хотите разместить вклад в банке на сумму 1 миллион 200 тысяч рублей
        //    //Срок вклада 1 год
        //    //Вам предложено 2 варианта
        //    //Вариант 1 - с ежемесячной капитализацией по ставке 22%
        //    //Вариант 2 - с начислением процентов в конце срока по ставке 22,5%
        //    //1) Определить, какая сумма у вас накопится к концу сроку вклада по обоим вариантам
        //    //2) Выбрать наиболее выгодный
        //    //3) Вывести результаты в консоль

//Вариант 1 - с ежемесячной капитализацией по ставке 22%
        int initialDepositAmount = 1_200_000;
        double percentPerMonth = 22.0 / 12; // 1,83 // лучше % писать 22 (без запятых)
        // в начале нужно записывать условия такими какие они есть и не производить разчеты

        for (int mount = 1; mount <= 12; mount++) {
            initialDepositAmount = (int) (initialDepositAmount + initialDepositAmount * percentPerMonth / 100);
        }
        System.out.println("Накопления по 1 варианту: " + initialDepositAmount);

//Вариант 2 - с начислением процентов в конце срока по ставке 22,5%
        int initialDepositAmount2 = 1_200_000;
        double percentPerYear = 22.5;

         initialDepositAmount = (int) (initialDepositAmount2 + initialDepositAmount2 * percentPerYear / 100);
        System.out.println("Накопления по 2 варианту: " + initialDepositAmount2);

// Выбрать наиболее выгодный
        if (initialDepositAmount > initialDepositAmount2) {
            System.out.println("Наиболее выгодный 1 вариант");
        } else if (initialDepositAmount < initialDepositAmount2) {
            System.out.println("Наиболее выгодный 2 вариант");
        } else {
            System.out.println("Оба варианта выгодные");
        }
    }

}
