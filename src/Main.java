public class Main {

    public static void main(String[] args) {
        var dog = 8.0;
        System.out.println(dog);
        var cat = 3.6;
        System.out.println(cat);
        var paper = 763789;
        System.out.println(paper);

        dog = dog + 4;
        System.out.println(dog);
        cat = cat + 4;
        System.out.println(cat);
        paper = paper + 4;
        System.out.println(paper);

        dog = dog - 3.5;
        System.out.println(dog);
        cat = cat - 1.6;
        System.out.println(cat);
        paper = paper - 7639;
        System.out.println(paper);

        var friend = 19;
        System.out.println(friend);
        friend = friend + 2;
        System.out.println(friend);
        friend = friend / 7;
        System.out.println(friend);

        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog / 3.5;
        System.out.println(frog);
        frog = frog + 4;
        System.out.println(frog);

        var firstBoxersWeight = 78.2;
        var secondBoxerWeight = 82.7;
        var totalWeight = firstBoxersWeight + secondBoxerWeight;
        System.out.println("Общая масса двух бойцов " + totalWeight + " килограммов!");
        var weightDifference = firstBoxersWeight - secondBoxerWeight;
        System.out.println("Разница в весе бойцов составляет " + weightDifference + " килограммов!");

        var weightDifference1 = secondBoxerWeight % firstBoxersWeight;
        System.out.println("Разница в весе бойцов составляет " + weightDifference1 + " килограммов!");

        var workHours  = 640;
        var norm = 8;
        var staff = workHours / norm;
        System.out.println("Всего работников компании - " + staff + " человек.");
        var expandedStaff = staff + 94;
        var newNorm = workHours / expandedStaff;
        System.out.println("Если в компании работает " + expandedStaff + " человек, то всего " + newNorm + " часов работы может быть поделено между сотрудниками.");
    }

}
