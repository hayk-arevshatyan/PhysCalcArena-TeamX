package com.physcalc;

import com.physcalc.model.BallisticsResult;
import com.physcalc.model.FreeFallResult;
import com.physcalc.model.RefractionResult;
import com.physcalc.physics.BallisticsCalculator;
import com.physcalc.physics.FreeFallCalculator;
import com.physcalc.physics.OpticsCalculator;
import com.physcalc.validation.InputValidator;

import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

// Ծրագրի գլխավոր class՝ մենյու, մուտքագրում, արդյունքների ցուցադրում և պատմություն
public class Main {

    private static Scanner scanner;
    private static InputValidator validator = new InputValidator();
    private static BallisticsCalculator ballistics = new BallisticsCalculator();
    private static OpticsCalculator optics = new OpticsCalculator();
    private static FreeFallCalculator freeFall = new FreeFallCalculator();

    // Հաշվարկների պատմություն
    private static ArrayList<String> history = new ArrayList<String>();

    // Միջավայրեր (օպտիկա)
    private static final String[] MEDIUM_NAMES = {"Օդ", "Ջուր", "Ապակի", "Ադամանդ"};
    private static final double[] MEDIUM_INDEXES = {1.0003, 1.333, 1.500, 2.417};

    // Մոլորակներ (ազատ անկում)
    private static final String[] PLANET_NAMES = {"Երկիր", "Մարս", "Լուսին"};
    private static final double[] PLANET_GRAVITY = {9.81, 3.72, 1.62};

    private static final String LINE = "========================================";

    public static void main(String[] args) {
        setupConsole();

        System.out.println("Այս ծրագիրը ստեղծվել է Եվրասիա միջազգային համալսարանի Java դասընթացի շրջանակներում։");
        System.out.println();
        System.out.println(LINE);
        System.out.println("             PHYS CALC ARENA");
        System.out.println("       Ֆիզիկական հաշվարկների համակարգ");
        System.out.println(LINE);

        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = readLine("Ընտրել գործողությունը՝ ").trim();

            if (choice.equals("1")) {
                ballisticsSection();
            } else if (choice.equals("2")) {
                opticsSection();
            } else if (choice.equals("3")) {
                freeFallSection();
            } else if (choice.equals("4")) {
                System.out.println("\nԴուք գտնվում եք հիմնական մենյուում։");
            } else if (choice.equals("0")) {
                System.out.println("\nՑտեսություն։");
                running = false;
            } else {
                System.out.println("\nՍխալ ընտրություն։ Խնդրում ենք մուտքագրել 1, 2, 3 կամ 4։");
            }
        }
    }

    // ---------- Կոնսոլի և մուտքի օգնող մեթոդներ ----------

    // Հայերեն տառերի ճիշտ ցուցադրման համար
    private static void setupConsole() {
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
            scanner = new Scanner(System.in, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            scanner = new Scanner(System.in);
        }
    }

    private static void printMainMenu() {
        System.out.println();
        System.out.println(LINE);
        System.out.println("              ՀԻՄՆԱԿԱՆ ՄԵՆՅՈՒ");
        System.out.println(LINE);
        System.out.println();
        System.out.println("1. Բալիստիկա — արկի թռիչքի հեռավորություն");
        System.out.println("2. Օպտիկա — լույսի բեկման անկյուն");
        System.out.println("3. Ազատ անկում — անկման ժամանակ և արագություն");
        System.out.println("4. Վերադառնալ հիմնական մենյու");
        System.out.println();
        System.out.println("(Ծրագրից դուրս գալու համար մուտքագրեք 0)");
        System.out.println();
    }

    // Կարդում է տող. եթե մուտքը փակվել է, ծրագիրը կանոնավոր ավարտվում է
    private static String readLine(String question) {
        System.out.print(question);
        if (!scanner.hasNextLine()) {
            System.out.println("\nՄուտքն ավարտվեց։ Ցտեսություն։");
            System.exit(0);
        }
        return scanner.nextLine();
    }

    // Կարդում է թիվ, մինչև օգտատերը ճիշտ թիվ մուտքագրի
    private static double readNumber(String question) {
        while (true) {
            String text = readLine(question);
            if (validator.isNumber(text)) {
                return validator.toNumber(text);
            }
            System.out.println("Սխալ․ պետք է մուտքագրել թիվ (օրինակ՝ 12.5)։");
        }
    }

    // Կարդում է դրական թիվ
    private static double readPositive(String question) {
        while (true) {
            double value = readNumber(question);
            if (validator.isPositive(value)) {
                return value;
            }
            System.out.println("Սխալ․ արժեքը պետք է լինի զրոյից մեծ։");
        }
    }

    // Արձակման անկյուն՝ 0 < անկյուն <= 90
    private static double readLaunchAngle() {
        while (true) {
            double angle = readNumber("Մուտքագրեք արձակման անկյունը (աստիճան, 0-ից մինչև 90)՝ ");
            if (validator.isLaunchAngleValid(angle)) {
                return angle;
            }
            System.out.println("Սխալ․ անկյունը պետք է լինի 0°-ից մեծ և 90°-ից փոքր կամ հավասար։");
        }
    }

    // Անկման անկյուն՝ 0 < անկյուն < 90
    private static double readIncidentAngle() {
        while (true) {
            double angle = readNumber("Մուտքագրեք անկման անկյունը (աստիճան, 0-ից մինչև 90)՝ ");
            if (validator.isIncidentAngleValid(angle)) {
                return angle;
            }
            System.out.println("Սխալ․ անկման անկյունը պետք է լինի 0°-ից մեծ և 90°-ից փոքր։");
        }
    }

    // Կարդում է ընտրություն 1..max
    private static int readChoice(String question, int max) {
        while (true) {
            String text = readLine(question);
            if (validator.isMenuChoiceValid(text, max)) {
                return Integer.parseInt(text.trim());
            }
            System.out.println("Սխալ ընտրություն։ Մուտքագրեք թիվ 1-ից մինչև " + max + "։");
        }
    }

    // Թիվը ձևաչափում է տասնորդական թվանշանների տրված քանակով (կետով)
    private static String fmt(double value, int digits) {
        return String.format(Locale.US, "%." + digits + "f", value);
    }

    // Տեքստը լրացնում է բացատներով մինչև տրված լայնությունը (աղյուսակի համար)
    private static String pad(String text, int width) {
        String result = text;
        while (result.length() < width) {
            result = result + " ";
        }
        return result;
    }

    private static void printResultTitle() {
        System.out.println();
        System.out.println(LINE);
        System.out.println("          ՀԱՇՎԱՐԿԻ ԱՐԴՅՈՒՆՔ");
        System.out.println(LINE);
        System.out.println();
    }

    private static void printSectionTitle(String title) {
        System.out.println();
        System.out.println(LINE);
        System.out.println("  " + title);
        System.out.println(LINE);
        System.out.println();
    }

    // Հաշվարկից հետո հարցնում է՝ ինչ անել։ Վերադարձնում է true, եթե պետք է կրկնել հաշվարկը
    private static boolean askWhatNext() {
        while (true) {
            System.out.println();
            System.out.println("1. Կատարել նոր հաշվարկ այս բաժնում");
            System.out.println("2. Դիտել հաշվարկների պատմությունը");
            System.out.println("3. Վերադառնալ հիմնական մենյու");
            int choice = readChoice("Ընտրեք՝ ", 3);
            if (choice == 1) {
                return true;
            } else if (choice == 2) {
                showHistory();
            } else {
                return false;
            }
        }
    }

    // ---------- Պատմություն ----------

    private static void showHistory() {
        System.out.println();
        System.out.println(LINE);
        System.out.println("         ՀԱՇՎԱՐԿՆԵՐԻ ՊԱՏՄՈՒԹՅՈՒՆ");
        System.out.println(LINE);
        if (history.isEmpty()) {
            System.out.println("\nՊատմությունը դատարկ է։ Դեռ հաշվարկ չի կատարվել։");
            return;
        }
        System.out.println();
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
    }

    // ---------- 1. Բալիստիկա ----------

    private static void ballisticsSection() {
        boolean again = true;
        while (again) {
            printSectionTitle("ԲԱԼԻՍՏԻԿԱ — արկի թռիչքի հեռավորություն");
            System.out.println("Բանաձև՝ R = (v₀² × sin(2θ)) / g");
            System.out.println();

            double speed = readPositive("Մուտքագրեք սկզբնական արագությունը (մ/վ)՝ ");
            double angle = readLaunchAngle();
            double gravity = readGravityOrDefault();

            BallisticsResult result = ballistics.calculate(speed, angle, gravity);
            showBallisticsResult(result);

            history.add("Բալիստիկա՝ v₀ = " + fmt(speed, 2) + " մ/վ, θ = " + fmt(angle, 1)
                    + "°, g = " + fmt(gravity, 2) + " մ/վ² → R = " + fmt(result.getRange(), 2) + " մ");

            int compare = readChoice("\nՑանկանո՞ւմ եք համեմատական հաշվարկ տարբեր անկյուններով (1 — այո, 2 — ոչ)՝ ", 2);
            if (compare == 1) {
                showAngleComparison(speed, gravity);
            }

            again = askWhatNext();
        }
    }

    // Հարցնում է g-ն կամ վերցնում է 9.81
    private static double readGravityOrDefault() {
        int choice = readChoice("Ազատ անկման արագացում՝ 1 — օգտագործել 9.81 մ/վ², 2 — մուտքագրել ինքս՝ ", 2);
        if (choice == 1) {
            return 9.81;
        }
        return readPositive("Մուտքագրեք g-ի արժեքը (մ/վ²)՝ ");
    }

    private static void showBallisticsResult(BallisticsResult result) {
        printResultTitle();
        System.out.println("Սկզբնական արագություն՝ " + fmt(result.getSpeed(), 2) + " մ/վ");
        System.out.println("Արձակման անկյուն՝ " + fmt(result.getAngle(), 1) + "°");
        System.out.println("Ազատ անկման արագացում՝ " + fmt(result.getGravity(), 2) + " մ/վ²");
        System.out.println("Թռիչքի հեռավորություն՝ " + fmt(result.getRange(), 2) + " մ");
        System.out.println();
        System.out.println(LINE);
    }

    // Համեմատում է 15°, 30°, 45°, 60°, 75° անկյունները
    private static void showAngleComparison(double speed, double gravity) {
        double[] angles = {15, 30, 45, 60, 75};
        double bestRange = -1;
        double bestAngle = 0;

        printSectionTitle("ԱՆԿՅՈՒՆՆԵՐԻ ՀԱՄԵՄԱՏՈՒՄ");
        System.out.println("Արագություն՝ " + fmt(speed, 2) + " մ/վ, g = " + fmt(gravity, 2) + " մ/վ²");
        System.out.println();
        System.out.println("Անկյուն      Հեռավորություն");
        System.out.println("----------------------------");

        for (int i = 0; i < angles.length; i++) {
            double range = ballistics.calculateRange(speed, angles[i], gravity);
            System.out.println(pad(fmt(angles[i], 0) + "°", 13) + fmt(range, 2) + " մ");
            if (range > bestRange) {
                bestRange = range;
                bestAngle = angles[i];
            }
        }

        System.out.println();
        System.out.println("Առավելագույն հեռավորությունն ապահովում է " + fmt(bestAngle, 0)
                + "° անկյունը՝ " + fmt(bestRange, 2) + " մ։");
        System.out.println("(Տեսականորեն առավելագույն հեռավորությունը ստացվում է 45° անկյան դեպքում։)");
    }

    // ---------- 2. Օպտիկա ----------

    private static void opticsSection() {
        boolean again = true;
        while (again) {
            printSectionTitle("ՕՊՏԻԿԱ — լույսի բեկման անկյուն");
            System.out.println("Սնելիուսի օրենք՝ n₁ × sin(θ₁) = n₂ × sin(θ₂)");

            System.out.println("\nԱռաջին միջավայր՝");
            printMediumList();
            int choice1 = readChoice("Ընտրեք առաջին միջավայրը՝ ", 5);
            String name1 = getMediumName(choice1);
            double n1 = getMediumIndex(choice1);

            System.out.println("\nԵրկրորդ միջավայր՝");
            printMediumList();
            int choice2 = readChoice("Ընտրեք երկրորդ միջավայրը՝ ", 5);
            String name2 = getMediumName(choice2);
            double n2 = getMediumIndex(choice2);

            System.out.println();
            double angle = readIncidentAngle();

            RefractionResult result = optics.calculate(name1, n1, name2, n2, angle);
            showRefractionResult(result);

            history.add("Օպտիկա՝ " + name1 + " (n = " + fmt(n1, 4) + ") → " + name2
                    + " (n = " + fmt(n2, 4) + "), θ₁ = " + fmt(angle, 2) + "° → "
                    + refractionShortText(result));

            again = askWhatNext();
        }
    }

    private static void printMediumList() {
        System.out.println("1. Օդ — 1.0003");
        System.out.println("2. Ջուր — 1.333");
        System.out.println("3. Ապակի — 1.500");
        System.out.println("4. Ադամանդ — 2.417");
        System.out.println("5. Մուտքագրել սեփական արժեքը");
    }

    private static String getMediumName(int choice) {
        if (choice == 5) {
            return "Սեփական միջավայր";
        }
        return MEDIUM_NAMES[choice - 1];
    }

    // Պատրաստի միջավայրի ցուցիչը կամ սեփական արժեքը
    private static double getMediumIndex(int choice) {
        if (choice == 5) {
            return readPositive("Մուտքագրեք բեկման ցուցիչը (դրական թիվ)՝ ");
        }
        return MEDIUM_INDEXES[choice - 1];
    }

    private static String refractionShortText(RefractionResult result) {
        if (result.isTotalReflection()) {
            return "լրիվ ներքին անդրադարձում";
        }
        return "θ₂ = " + fmt(result.getRefractedAngle(), 2) + "°";
    }

    private static void showRefractionResult(RefractionResult result) {
        printResultTitle();
        System.out.println("Առաջին միջավայր՝ " + result.getMedium1Name());
        System.out.println("Երկրորդ միջավայր՝ " + result.getMedium2Name());
        System.out.println("Բեկման ցուցիչ n₁՝ " + fmt(result.getN1(), 4));
        System.out.println("Բեկման ցուցիչ n₂՝ " + fmt(result.getN2(), 4));
        System.out.println("Անկման անկյուն՝ " + fmt(result.getIncidentAngle(), 2) + "°");

        if (result.isTotalReflection()) {
            System.out.println("Բեկման անկյուն՝ գոյություն չունի");
            System.out.println();
            System.out.println("Տեղի է ունենում լրիվ ներքին անդրադարձում։");
            System.out.println("Լույսը չի անցնում երկրորդ միջավայր, այլ ամբողջությամբ անդրադառնում է։");
        } else {
            System.out.println("Բեկման անկյուն՝ " + fmt(result.getRefractedAngle(), 2) + "°");
        }

        if (result.hasCriticalAngle()) {
            System.out.println("Կրիտիկական անկյուն՝ " + fmt(result.getCriticalAngle(), 2) + "°");
        }

        System.out.println();
        System.out.println(LINE);
    }

    // ---------- 3. Ազատ անկում ----------

    private static void freeFallSection() {
        boolean again = true;
        while (again) {
            printSectionTitle("ԱԶԱՏ ԱՆԿՈՒՄ — անկման ժամանակ և արագություն");
            System.out.println("Բանաձևեր՝ t = √(2h / g),  v = √(2gh)");
            System.out.println();

            double height = readPositive("Մուտքագրեք բարձրությունը (մ)՝ ");

            System.out.println();
            System.out.println("1. Երկիր — 9.81 մ/վ²");
            System.out.println("2. Մարս — 3.72 մ/վ²");
            System.out.println("3. Լուսին — 1.62 մ/վ²");
            System.out.println("4. Սեփական արժեք");
            int choice = readChoice("Ընտրեք մոլորակը՝ ", 4);

            String planetName;
            double gravity;
            if (choice == 4) {
                planetName = "Սեփական արժեք";
                gravity = readPositive("Մուտքագրեք g-ի արժեքը (մ/վ²)՝ ");
            } else {
                planetName = PLANET_NAMES[choice - 1];
                gravity = PLANET_GRAVITY[choice - 1];
            }

            FreeFallResult result = freeFall.calculate(height, planetName, gravity);
            showFreeFallResult(result);

            history.add("Ազատ անկում՝ h = " + fmt(height, 2) + " մ, " + planetName
                    + " (g = " + fmt(gravity, 2) + " մ/վ²) → t = " + fmt(result.getTime(), 2)
                    + " վ, v = " + fmt(result.getFinalSpeed(), 2) + " մ/վ");

            int compare = readChoice("\nՑանկանո՞ւմ եք համեմատել 5 մ, 20 մ և 80 մ բարձրությունների համար (1 — այո, 2 — ոչ)՝ ", 2);
            if (compare == 1) {
                showHeightComparison(planetName, gravity);
            }

            again = askWhatNext();
        }
    }

    private static void showFreeFallResult(FreeFallResult result) {
        printResultTitle();
        System.out.println("Բարձրություն՝ " + fmt(result.getHeight(), 2) + " մ");
        System.out.println("Մոլորակ՝ " + result.getPlanetName());
        System.out.println("Ազատ անկման արագացում՝ " + fmt(result.getGravity(), 2) + " մ/վ²");
        System.out.println("Անկման ժամանակ՝ " + fmt(result.getTime(), 2) + " վ");
        System.out.println("Վերջնական արագություն՝ " + fmt(result.getFinalSpeed(), 2) + " մ/վ");
        System.out.println();
        System.out.println(LINE);
    }

    // Համեմատում է 5 մ, 20 մ և 80 մ բարձրությունները
    private static void showHeightComparison(String planetName, double gravity) {
        double[] heights = {5, 20, 80};
        double[] times = new double[heights.length];

        printSectionTitle("ԲԱՐՁՐՈՒԹՅՈՒՆՆԵՐԻ ՀԱՄԵՄԱՏՈՒՄ");
        System.out.println("Մոլորակ՝ " + planetName + ", g = " + fmt(gravity, 2) + " մ/վ²");
        System.out.println();
        System.out.println("Բարձրություն   Ժամանակ    Արագություն");
        System.out.println("---------------------------------------");

        for (int i = 0; i < heights.length; i++) {
            times[i] = freeFall.calculateTime(heights[i], gravity);
            double speed = freeFall.calculateFinalSpeed(heights[i], gravity);
            System.out.println(pad(fmt(heights[i], 0) + " մ", 15) + pad(fmt(times[i], 2) + " վ", 11)
                    + fmt(speed, 2) + " մ/վ");
        }

        System.out.println();
        System.out.println("Բարձրությունը 5 մ-ից 20 մ դարձնելիս (4 անգամ ավելի) ժամանակը մեծանում է "
                + fmt(times[1] / times[0], 2) + " անգամ։");
        System.out.println("Բարձրությունը 20 մ-ից 80 մ դարձնելիս (4 անգամ ավելի) ժամանակը մեծանում է "
                + fmt(times[2] / times[1], 2) + " անգամ։");
        System.out.println("Եզրակացություն՝ բարձրությունը 4 անգամ մեծացնելիս անկման ժամանակը մեծանում է 2 անգամ,");
        System.out.println("քանի որ t = √(2h / g), իսկ √4 = 2։");
    }
}
