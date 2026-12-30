package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val SAT_2014_POVERTY_TABLE =
    "Poverty & Gender Distribution by Town (Q48–Q52):\n" +
        "Town | % Below Poverty Line | Below Poverty M:F | Above Poverty M:F\n" +
        "A    | 16%                  | 4:3               | 3:2\n" +
        "B    | 18%                  | 3:4               | 5:7\n" +
        "C    | 26%                  | 2:3               | 4:5\n" +
        "D    | 28%                  | 5:6               | 1:2\n" +
        "E    | 12.5%                | 3:2               | 6:5\n" +
        "F    | 36%                  | 4:5               | 2:3"

private const val SAT_2014_SCHOOL_TABLE =
    "School Population by Grade Level & Gender (Total = 100):\n" +
        "Freshman:  Males 8  | Females 17 | Total 25\n" +
        "Sophomore: Males 15 | Females 10 | Total 25\n" +
        "Junior:    Males 12 | Females 13 | Total 25\n" +
        "Senior:    Males 15 | Females 10 | Total 25\n" +
        "Total:     Males 50 | Females 50 | Total 100"

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — Scholastic Aptitude Test (Social Science)
 * Subject Code: 03 | Booklet Code: 063 | Questions 36 – 60 (Quantitative Reasoning)
 */
fun createEntrance2014SocSatPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_soc_sat_q36",
        prompt = "36. If the system of linear inequalities\n   ax + 2y > 6\n   6x − 4y > 8\nhas no solution, what is a possible value of a?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("−3", "−2", "3", "2"),
        correctOptionIndex = 0,
        marks = 1,
        topicTag = "Quantitative • Systems of Inequalities",
        explanation = "Dividing 6x − 4y > 8 by −2 flips the inequality to −3x + 2y < −4. Setting a = −3 gives −3x + 2y > 6, which cannot simultaneously hold with −3x + 2y < −4.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q37",
        prompt = "37. Which system of linear inequalities defines the domain of √(2x − y − 4) + ln(2x + y − 2)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "y < 2x − 4 and y ≥ −2x + 2",
            "y ≤ 2x − 4 and y > −2x + 2",
            "y < 2x − 4 and y ≤ −2x + 2",
            "y ≤ 2x − 4 and y < −2x + 2",
        ),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Quantitative • Functions & Domains",
        explanation = "The square root requires 2x − y − 4 ≥ 0 ⇒ y ≤ 2x − 4, and the natural logarithm requires 2x + y − 2 > 0 ⇒ y > −2x + 2.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q38",
        prompt = "38. At present Meron is three years younger than her brother Tamirat. If Tamirat is n years old now, what will be the sum of their ages three years from now?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2n", "2n − 3", "2n + 3", "3n + 1"),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Quantitative • Age Algebra",
        explanation = "In 3 years Tamirat will be (n + 3) and Meron will be (n − 3 + 3) = n. Their sum is (n + 3) + n = 2n + 3.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q39",
        prompt = "39. A large square pizza has 49 pieces. Ali, Alemu, and Abebe ate all the pieces in the ratio 4 : 2 : 1, respectively. How many pieces did Alemu eat?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("14 pieces", "12 pieces", "18 pieces", "10 pieces"),
        correctOptionIndex = 0,
        marks = 1,
        topicTag = "Quantitative • Ratios & Proportions",
        explanation = "Total ratio parts = 4 + 2 + 1 = 7. Each part is 49 ÷ 7 = 7 pieces, so Alemu ate 2 × 7 = 14 pieces.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q40",
        prompt = "40. By selling a book for 258 birr a publisher gains 20% profit. For how much should he sell it to gain 30% profit?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("379.5 birr", "269.5 birr", "369.8 birr", "279.5 birr"),
        correctOptionIndex = 3,
        marks = 1,
        topicTag = "Quantitative • Profit & Percentage",
        explanation = "Cost price = 258 ÷ 1.20 = 215 birr. Selling at a 30% profit gives 215 × 1.30 = 279.5 birr.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q41",
        prompt = "41. In a right-angled triangle with legs a, b and hypotenuse c (a² + b² = c²), the shorter leg is 10 cm less than the other leg and the hypotenuse is 10 cm longer than the other leg. What is the length of the hypotenuse?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("60 cm", "50 cm", "40 cm", "30 cm"),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Quantitative • Pythagorean Theorem",
        explanation = "Let the middle leg be b. Then (b − 10)² + b² = (b + 10)² ⇒ b² = 40b ⇒ b = 40 cm, giving sides 30-40-50. Hypotenuse = 50 cm.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q42",
        prompt = "42. Abebe is scheduled to get a raise of birr 250 every 6 months during his first years on the job. If his starting salary is birr 25,250 per year, what is his annual salary at the end of 3 years?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Birr 26,750", "Birr 27,000", "Birr 26,500", "Birr 27,250"),
        correctOptionIndex = 0,
        marks = 1,
        topicTag = "Quantitative • Arithmetic Progression",
        explanation = "Over 3 years (36 months), there are 36 ÷ 6 = 6 six-month raises of 250 birr each: 25,250 + 6(250) = Birr 26,750.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q43",
        prompt = "43. A certain car loses one-tenth of its value each year. If the car is worth Birr 28,000 today, how much will it be worth 4 years from now?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Birr 25,200", "Birr 22,689", "Birr 18,370.80", "Birr 9,629.20"),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Quantitative • Exponential Depreciation",
        explanation = "Retaining 90% per year gives V = 28,000 × (0.9)⁴ = 28,000 × 0.6561 = Birr 18,370.80.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q44",
        prompt = "44. A theater has 38 rows of seats. The first row has 17 seats, the second row has 20 seats, the third row has 23 seats, and so on. What is the total seat capacity of the theater?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2765", "2755", "2627", "2565"),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Quantitative • Arithmetic Series",
        explanation = "With a₁ = 17, d = 3, and n = 38: S₃₈ = (38/2)[2(17) + 37(3)] = 19 × (34 + 111) = 19 × 145 = 2,755.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q45",
        prompt = "45. Suppose a ball is dropped from a height of 15 m and always rebounds to 2/3 of its previous height. If it bounces indefinitely, what is the total distance it travels until it comes to rest?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("65 m", "60 m", "45 m", "75 m"),
        correctOptionIndex = 3,
        marks = 1,
        topicTag = "Quantitative • Infinite Geometric Series",
        explanation = "Total distance = h + 2h·(r/(1 − r)) = 15 + 2(15)[(2/3)/(1/3)] = 15 + 60 = 75 m.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q46",
        prompt = "46. A manufacturer produces two types of telephones. The more expensive model takes 1 hour to manufacture and 30 minutes to assemble; the less expensive model takes 45 minutes to manufacture and 15 minutes to assemble. If the company allocates 150 hours for manufacturing and 60 hours for assembly, how many of each type can be produced?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "60 of the more expensive model; 90 of the less expensive model",
            "60 of the more expensive model; 120 of the less expensive model",
            "15 of the more expensive model; 120 of the less expensive model",
            "15 of the more expensive model; 90 of the less expensive model",
        ),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Quantitative • Linear Systems",
        explanation = "x + 0.75y = 150 and 0.5x + 0.25y = 60 ⇒ x + 0.5y = 120. Subtracting gives 0.25y = 30 ⇒ y = 120 (less expensive) and x = 60 (more expensive).",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q47",
        prompt = "47. What are the values of A and B so that the line Ax + By = 4 passes through the points (1, 3) and (−2, 4)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "A = 2 and B = 6",
            "A = 2/5 and B = 6/5",
            "A = 6 and B = 2",
            "A = 6/5 and B = 2/5",
        ),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Quantitative • Coordinate Geometry",
        explanation = "From A + 3B = 4 and −2A + 4B = 4 (⇒ −A + 2B = 2), adding gives 5B = 6 ⇒ B = 6/5, and A = 4 − 18/5 = 2/5.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q48",
        prompt = "48. What will be the number of females below the poverty line in town C if the population of town C is 5,000?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("785", "780", "875", "870"),
        correctOptionIndex = 1,
        marks = 1,
        contextPassage = SAT_2014_POVERTY_TABLE,
        topicTag = "Quantitative • Data Interpretation",
        explanation = "Below poverty population in town C = 26% of 5,000 = 1,300. Females share 3/(2 + 3) = 3/5 of this: 1,300 × (3/5) = 780.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q49",
        prompt = "49. What will be the approximate number of females above the poverty line in town A if the population of town A is 4,400?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1487", "1484", "1578", "1478"),
        correctOptionIndex = 3,
        marks = 1,
        contextPassage = SAT_2014_POVERTY_TABLE,
        topicTag = "Quantitative • Data Interpretation",
        explanation = "Above poverty in town A = (100% − 16%) = 84% of 4,400 = 3,696. Females represent 2/5 of those above poverty: 3,696 × (2/5) = 1,478.4 ≈ 1,478.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q50",
        prompt = "50. If the male population above the poverty line for town B is 4,100, then what is the total population of town B?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("12000", "14000", "13000", "12500"),
        correctOptionIndex = 0,
        marks = 1,
        contextPassage = SAT_2014_POVERTY_TABLE,
        topicTag = "Quantitative • Data Interpretation",
        explanation = "Above poverty in town B is 82%, and males are 5/12 of that: (0.82 × 5 / 12) × Pop_B = 4,100 ⇒ Pop_B = 4,100 × 12 / 4.1 = 12,000.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q51",
        prompt = "51. If the male population below the poverty line for town F is 2,000, then what is the population of females above the poverty line in that town?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("3900", "4200", "4800", "3800"),
        correctOptionIndex = 2,
        marks = 1,
        contextPassage = SAT_2014_POVERTY_TABLE,
        topicTag = "Quantitative • Data Interpretation",
        explanation = "Below poverty in F is 36%, with males 4/9 of that: 0.36 × (4/9) × Pop_F = 0.16 Pop_F = 2,000 ⇒ Pop_F = 12,500. Above poverty is 64% × 12,500 = 8,000; females = 8,000 × 3/5 = 4,800.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q52",
        prompt = "52. If the population of males below the poverty line for town C is 624 and that for town E is 675, then the total populations of town C and town E are in the ratio:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2:3", "3:4", "3:5", "2:5"),
        correctOptionIndex = 0,
        marks = 1,
        contextPassage = SAT_2014_POVERTY_TABLE,
        topicTag = "Quantitative • Data Interpretation",
        explanation = "Town C: 0.26 × (2/5) × Pop_C = 624 ⇒ Pop_C = 6,000. Town E: 0.125 × (3/5) × Pop_E = 675 ⇒ Pop_E = 9,000. Ratio = 6,000 : 9,000 = 2 : 3.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q53",
        prompt = "53. Two fair dice are rolled and the numbers on top are added. What is the probability that the sum is less than 4?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("5/6", "5/36", "1/12", "1/6"),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Quantitative • Probability",
        explanation = "Favorable pairs with sum < 4 out of 36 outcomes are (1,1), (1,2), and (2,1) — 3 outcomes, so P = 3/36 = 1/12.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q54",
        prompt = "54. Based on the school population table, out of the 100 students, what is the probability of randomly selecting a student who is either a female or a senior?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("25/100", "60/100", "10/100", "65/100"),
        correctOptionIndex = 3,
        marks = 1,
        contextPassage = SAT_2014_SCHOOL_TABLE,
        topicTag = "Quantitative • Probability",
        explanation = "P(Female ∪ Senior) = P(Female) + P(Senior) − P(Female ∩ Senior) = (50 + 25 − 10)/100 = 65/100.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q55",
        prompt = "55. Last year a phone model had a battery that lasted 12 hours. This year the battery lasts only for 8.16 hours. What percent has the battery life decreased?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("32", "47", "54", "68"),
        correctOptionIndex = 0,
        marks = 1,
        topicTag = "Quantitative • Percentage Change",
        explanation = "Decrease = 12 − 8.16 = 3.84 hours. Percent decrease = (3.84 / 12) × 100% = 32%.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q56",
        prompt = "56. A library normally collects 47 birr in fees in a month, but in March it collected 59.22 birr. What is the percent increase in fees collected in March?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("79", "62", "26", "20.6"),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Quantitative • Percentage Change",
        explanation = "Increase = 59.22 − 47 = 12.22 birr. Percent increase = (12.22 / 47) × 100% = 26%.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q57",
        prompt = "57. For a ≠ 0 and a ≠ −1, the expression (a + 1)/a² + 2a/(a + 1) − 2 simplifies to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "(1 + 2a)/(a³ + a²)",
            "(2 − a³)/(a³ + a²)",
            "(1 + 2a − a²)/(a³ + a²)",
            "(a² − 3)/(a³ + a²)",
        ),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Quantitative • Rational Expressions",
        explanation = "Common denominator a²(a+1) = a³ + a² gives numerator (a + 1)² + 2a³ − 2a²(a + 1) = a² + 2a + 1 + 2a³ − 2a³ − 2a² = 1 + 2a − a².",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q58",
        prompt = "58. If f(x) = x² − 5x + 1, then f(x + 2) is equal to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("x² − x + 1", "x² − x − 6", "x² − x − 1", "x² − x − 5"),
        correctOptionIndex = 3,
        marks = 1,
        topicTag = "Quantitative • Function Evaluation",
        explanation = "f(x + 2) = (x + 2)² − 5(x + 2) + 1 = x² + 4x + 4 − 5x − 10 + 1 = x² − x − 5.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q59",
        prompt = "59. Given that \"7 less than the product of 5 and a number x is 213,\" compare Quantity A (= x) and Quantity B (= 44):",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Quantity B is greater than quantity A.",
            "Quantity A is greater than quantity B.",
            "The relationship cannot be determined.",
            "The two quantities are equal.",
        ),
        correctOptionIndex = 3,
        marks = 1,
        topicTag = "Quantitative • Quantitative Comparison",
        explanation = "5x − 7 = 213 ⇒ 5x = 220 ⇒ x = 44. Therefore Quantity A equals Quantity B.",
    ),
    ExamQuestion(
        id = "ee2014_soc_sat_q60",
        prompt = "60. Compare Quantity A (= 2¹² + 2¹² + 2¹² + 2¹²) and Quantity B (= 8¹²):",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Quantity B is greater than quantity A.",
            "Quantity A is greater than quantity B.",
            "The relationship cannot be determined.",
            "The two quantities are equal.",
        ),
        correctOptionIndex = 0,
        marks = 1,
        topicTag = "Quantitative • Quantitative Comparison",
        explanation = "Quantity A = 4 × 2¹² = 2² × 2¹² = 2¹⁴, whereas Quantity B = 8¹² = (2³)¹² = 2³⁶. Clearly 2³⁶ > 2¹⁴, so Quantity B is greater.",
    ),
)

fun createEntrance2014SocSatQuestions(): List<ExamQuestion> =
    createEntrance2014SocSatPart1() + createEntrance2014SocSatPart2()
