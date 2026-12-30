package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val SAT_2015_ENROLLMENT_TABLES =
    "Student Enrollment at a College (Total enrollment: 4,800)\n" +
        "Distribution by Class & Gender:\n" +
        "• Freshman (1st Year): Male 1,000 | Female 800 | Total 1,800\n" +
        "• Sophomore (2nd Year): Male 750 | Female 450 | Total 1,200\n" +
        "• Junior (3rd Year): Male 620 | Female 380 | Total 1,000\n" +
        "• Senior (4th Year): Male 480 | Female 320 | Total 800\n" +
        "• Overall Total: Male 2,850 | Female 1,950 | Total 4,800\n\n" +
        "Percent Majoring by Academic Area:\n" +
        "• Social Science: 30% | Natural Science: 50% | Other Science: 20%"

/**
 * ESSLCE Hamlie 2015 E.C. (July 2023) — Scholastic Aptitude Test (SAT) | 60 Questions Total
 * Subject Code: 03 | Booklet Code: 432
 */
fun createEntrance2015NatSatQuestions(): List<ExamQuestion> =
    createEntrance2015NatSatPart1() + createEntrance2015NatSatPart2()

fun createEntrance2015NatSatPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2015_nat_sat_q36",
        prompt = "36. Which one of the following is true for every natural number n?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "(n + 1)³ ≥ n³ + 1",
            "6ⁿ - 1 ≤ 625",
            "(n + 1)² ≤ n² - 2n + 1",
            "n² ≥ n!",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Quantitative — Inequalities",
        explanation = "Expanding (n + 1)³ yields n³ + 3n² + 3n + 1, which is strictly greater than n³ + 1 for every positive natural number n ≥ 1.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q37",
        prompt = "37. Based on the college enrollment data, what is the ratio of the number of male freshman social science students to the number of female sophomore natural science students?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("9 to 20", "4 to 3", "20 to 9", "3 to 4"),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = SAT_2015_ENROLLMENT_TABLES,
        topicTag = "Data Interpretation & Ratios",
        explanation = "Male freshmen in Social Science = 1,000 × 30% = 300. Female sophomores in Natural Science = 450 × 50% = 225. Ratio = 300 : 225 = 4 : 3.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q38",
        prompt = "38. If the total enrollment is 20 percent greater than it was five years ago, what was the total enrollment five years ago?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("3,600", "4,600", "3,000", "4,000"),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = SAT_2015_ENROLLMENT_TABLES,
        topicTag = "Data Interpretation & Percentages",
        explanation = "Let E be enrollment 5 years ago. 1.20 E = 4,800 ⇒ E = 4,800 / 1.2 = 4,000.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q39",
        prompt = "39. How many students are either juniors or males or both?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1,000", "2,850", "620", "3,230"),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = SAT_2015_ENROLLMENT_TABLES,
        topicTag = "Sets & Inclusion-Exclusion",
        explanation = "|Juniors ∪ Males| = Total Juniors (1,000) + Total Males (2,850) - Male Juniors (620) = 3,230.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q40",
        prompt = "40. In which enrollment class do the female students have the highest percentage?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Freshman", "Junior", "Sophomore", "Senior"),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = SAT_2015_ENROLLMENT_TABLES,
        topicTag = "Data Interpretation & Proportions",
        explanation = "Female percentages: Freshman = 800/1800 = 44.4%, Senior = 320/800 = 40.0%, Junior = 380/1000 = 38.0%, Sophomore = 450/1200 = 37.5%. Freshman is highest.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q41",
        prompt = "41. What is the number of male junior social science students?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("310", "620", "186", "500"),
        correctOptionIndex = 2, // C
        marks = 1,
        contextPassage = SAT_2015_ENROLLMENT_TABLES,
        topicTag = "Data Interpretation & Percentages",
        explanation = "There are 620 male juniors, and 30% major in Social Science: 620 × 0.30 = 186.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q42",
        prompt = "42. If your total income is 12,000 Birr per month and you can't spend more than 60% on housing, what is the maximum amount of your total income that can be spent on housing?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("9,000 Birr", "5,600 Birr", "6,000 Birr", "7,200 Birr"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Percentages",
        explanation = "60% of 12,000 Birr = 0.60 × 12,000 = 7,200 Birr.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q43",
        prompt = "43. Suppose that the perimeter of a rectangular farm is 80 meter. If the farm is y meter long and x meter wide then which one of the following functions of x will model the total area of the farm in square meter?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "f(x) = -x² + 40x",
            "g(x) = x² - 40x",
            "h(x) = -2x² + 80x",
            "k(x) = 2x² + 80x",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Algebraic Modeling",
        explanation = "Perimeter 2x + 2y = 80 ⇒ y = 40 - x. Area = x·y = x(40 - x) = -x² + 40x.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q44",
        prompt = "44. Which one of the following is the coefficient of x³y in the expansion of the algebraic expression (x + y)⁴?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2", "6", "4", "3"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Binomial Theorem",
        explanation = "In (x + y)⁴ = x⁴ + 4x³y + 6x²y² + 4xy³ + y⁴, the coefficient of x³y is C(4, 1) = 4.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q45",
        prompt = "45. Which one of the following is the degree of the polynomial function f(x) = (2x + 7)⁵(3x - 1)²?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("6", "5", "7", "2"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Polynomials",
        explanation = "Multiplying degree 5 and degree 2 polynomials adds their highest exponents: 5 + 2 = 7.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q46",
        prompt = "46. Which one of the following is necessarily true about any real numbers x and y?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "(x - y)² ≤ (x + y)²",
            "(x + y)² ≤ (x - y)²",
            "|x + y| ≥ |x - y|",
            "|x + y| = |-x - y|",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Absolute Value & Real Numbers",
        explanation = "Since |-u| = |u| for every real number u, setting u = x + y gives |-x - y| = |-(x + y)| = |x + y| unconditionally.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q47",
        prompt = "47. Suppose {aₙ}ₙ₌₁^∞ is an arithmetic sequence and a₅ + a₈ = 41 and a₈ - a₅ = 9, then which one of the following is the sequence?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "2, 5, 8, 11, 14, ...",
            "4, 7, 10, 13, 16, ...",
            "1, 4, 7, 10, 13, ...",
            "3, 6, 9, 12, 15, ...",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Arithmetic Sequences",
        explanation = "Adding gives 2a₈ = 50 ⇒ a₈ = 25 and a₅ = 16. Common difference d = (25 - 16)/3 = 3, and a₁ = 16 - 4(3) = 4. The sequence is 4, 7, 10, 13, 16, ...",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q48",
        prompt = "48. Which one of the following is the 100th term of the geometric sequence {Gₙ}ₙ₌₁^∞, where Gₙ / Gₙ₋₁ = -1 (printed as Gₙ + Gₙ₋₁ = -1) and G₃ = 5?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1", "-5", "5", "-1"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Geometric Sequences",
        explanation = "With alternating common ratio r = -1 and G₃ = 5, all odd terms equal +5 and all even terms equal -5. Thus the 100th term G₁₀₀ = -5.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q49",
        prompt = "49. If the n-th term of the arithmetic sequence {aₙ}ₙ₌₁^∞ is given by aₙ = 3n - 2, then which one of the following is the sum of the first seven terms of the sequence?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("70", "19", "72", "28"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Arithmetic Series",
        explanation = "a₁ = 3(1) - 2 = 1 and a₇ = 3(7) - 2 = 19. S₇ = (7/2)(a₁ + a₇) = (7/2)(20) = 70.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q50",
        prompt = "50. Which one of the following is the sum of the first six terms of the geometric sequence {3(1/2)^(n-1)}ₙ₌₁^∞?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("93/16", "189/32", "45/8", "381/64"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Geometric Series",
        explanation = "With a₁ = 3 and r = 1/2, S₆ = 3(1 - (1/2)⁶) / (1 - 1/2) = 6(1 - 1/64) = 6 × 63/64 = 189/32.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q51",
        prompt = "51. Consider the system of linear equations x - 2y = 3 and -3x + 2y = 1. Then which one of the following is true about the system?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The system has no solution.",
            "The system has infinite solutions.",
            "The system has two different solutions.",
            "The system has unique solution.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Systems of Linear Equations",
        explanation = "Coefficient determinant is (1)(2) - (-2)(-3) = 2 - 6 = -4 ≠ 0 (non-parallel lines), so the system has a unique solution (-2, -5/2).",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q52",
        prompt = "52. Suppose you want to select a 3-person committee from a group of 7 teachers. How many ways are there to do this?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("210", "35", "60", "120"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Combinations",
        explanation = "Order does not matter in forming a committee: C(7, 3) = (7 × 6 × 5) / (3 × 2 × 1) = 35.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q53",
        prompt = "53. A box contains 12 pieces of paper, each of which has the name of one of the 12 students in a class consisting of 7 male and 5 female students, all with different names. What is the probability of a randomly selected piece of paper has a female student name?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("5/12", "5/7", "7/12", "7/5"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Probability",
        explanation = "Probability = favorable female names / total names = 5 / 12.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q54",
        prompt = "54. According to surveys in an area, 25% of the trees planted did not grow in the year 2011 E.C. and 35% of the trees planted did not grow in the year 2014 E.C. What was the percentage increase in the fraction of trees planted that did not grow from the year 2011 E.C. to the year 2014 E.C.?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("60%", "40%", "50%", "30%"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Percentage Change",
        explanation = "Relative percentage increase from 25% to 35% is ((35 - 25) / 25) × 100% = (10/25) × 100% = 40%.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q55",
        prompt = "55. A lake was 30 m deep. Two months later, its depth decreased by 20%. If the depth of the lake increased from where it was after two months by 15% in three months' time, what was the cumulative percentage change in the depth of the lake during the five months?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("6%", "5%", "8%", "10%"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Successive Percentage Change",
        explanation = "After -20%: 30 × 0.80 = 24 m. After +15%: 24 × 1.15 = 27.6 m. Net change = (30 - 27.6)/30 = 2.4/30 = 8% decrease.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q56",
        prompt = "56. Which one of the following is the solution set of the system of linear equations given by x + y = 1 and 3x - y = 7?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("{(-1, 2)}", "{(2, -1)}", "{(2, 1)}", "{(-2, 1)}"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Systems of Linear Equations",
        explanation = "Adding the two equations eliminates y: 4x = 8 ⇒ x = 2. Substituting back gives 2 + y = 1 ⇒ y = -1, i.e., {(2, -1)}.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q57",
        prompt = "57. Which one of the following ordered pair of numbers is NOT in the solution of the system of linear inequalities x + y ≥ 1 and x - 2y ≤ 2?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("(1, 2)", "(2, 1)", "(-1, 2)", "(2, -1)"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Linear Inequalities",
        explanation = "Testing (2, -1) in x - 2y ≤ 2 gives 2 - 2(-1) = 4 ≤ 2, which is false.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q58",
        prompt = "58. Given the system of linear inequalities: ax + by ≥ c and ax + by ≤ c, for arbitrary constants a, b and c in ℝ with c ≠ 0, then which one of the following is true about the solution set of the system?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "{(x, y): ax + by ≥ c}",
            "{(x, y): ax + by ≤ c}",
            "{(x, y): ax + by = c}",
            "{(x, y): ax + by ≠ c}",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Linear Inequalities",
        explanation = "A quantity that is simultaneously ≥ c and ≤ c must equal c, so the intersection is the boundary line ax + by = c.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q59",
        prompt = "59. A woman spent one fifth of her salary for clothing, two fifth of her salary for different bills and 100 Birr for her transport. After covering all these costs she is left with 4,500 Birr. What was the salary she received?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("11,500 Birr", "12,500 Birr", "13,500 Birr", "10,500 Birr"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Word Problems & Linear Equations",
        explanation = "Remaining fraction after 1/5 + 2/5 = 3/5 is 2/5. Thus (2/5)S - 100 = 4,500 ⇒ (2/5)S = 4,600 ⇒ S = 4,600 × 5/2 = 11,500 Birr.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q60",
        prompt = "60. During the sunshine, an upright building 16 meters tall is casting a shadow of 12 meters long. At the same time, a nearby upright building is casting a shadow of 18 meters long. If the lengths of the shadows are proportional to the heights of the buildings, what is the height, in meter, of the taller building?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("32", "17", "36", "24"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Proportions & Similar Triangles",
        explanation = "By shadow proportion, H / 18 = 16 / 12 ⇒ H = (16 × 18) / 12 = 24 m.",
    ),
)
