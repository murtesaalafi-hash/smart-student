package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val SAT_2014_EXPENDITURE_TABLE =
    "Annual Firm Expenditure Table (in millions of Birr):\n" +
        "• 2006: Salary = 314 | Fuel & Transport = 92 | Bonus = 3.0 | Interest = 24 | Taxes = 85\n" +
        "• 2007: Salary = 258 | Fuel & Transport = 110 | Bonus = 2.5 | Interest = 33 | Taxes = 71\n" +
        "• 2008: Salary = 732 | Fuel & Transport = 131 | Bonus = 3.4 | Interest = 28 | Taxes = 112\n" +
        "• 2009: Salary = 450 | Fuel & Transport = 104 | Bonus = 2.6 | Interest = 31 | Taxes = 98\n" +
        "• 2010: Salary = 370 | Fuel & Transport = 125 | Bonus = 3.8 | Interest = 42 | Taxes = 93"

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — Scholastic Aptitude Test (Natural Science)
 * Subject Code: 03 | Booklet Code: 074 | Section Two: Quantitative Reasoning (Questions 36 – 60)
 */
fun createEntrance2014NatSatPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_nat_sat_q36",
        prompt = "36. Suppose a chain letter is started by sending a letter to five people and the letter requires each person who receives the letter to send it on to five additional people. Assume that no person receives more than one letter. How many letters are sent all together if the chain reaches the eighth stage?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("480,280", "488,280", "390,625", "490,625"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Geometric Series",
        explanation = "Total letters = 5 + 5² + ... + 5⁸ = 5(5⁸ - 1)/(5 - 1) = 5(390,625 - 1)/4 = 5 × 97,656 = 488,280.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q37",
        prompt = "37. If the line passing through (x, y) and (-1, 2) has a slope of 3 and the line passing through (x, y) and (2, -1) has a slope of 1, then (x, y) equals:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("(4, -7)", "(-4, 7)", "(-4, -7)", "(4, 7)"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Linear Equations",
        explanation = "From slope 3: (y - 2)/(x + 1) = 3 ⇒ y = 3x + 5. From slope 1: (y + 1)/(x - 2) = 1 ⇒ y = x - 3. Solving 3x + 5 = x - 3 gives x = -4 and y = -7.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q38",
        prompt = "38. Ali wants to invest a total of Birr 20,000 so that his yearly interest is Birr 1690. If he invests part of it in a bank yielding 8% profit and the other part in a stock at 9.5% profit, how much should he invest at each rate?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Birr 8000 at 9.5%; Birr 12000 at 8%",
            "Birr 6000 at 9.5%; Birr 14000 at 8%",
            "Birr 9000 at 9.5%; Birr 11000 at 8%",
            "Birr 7500 at 9.5%; Birr 12500 at 8%",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Word Problems & Interest",
        explanation = "Let x be invested at 9.5%: 0.095x + 0.08(20,000 - x) = 1690 ⇒ 0.015x + 1600 = 1690 ⇒ x = 90 / 0.015 = 6000. Thus Birr 6000 at 9.5% and Birr 14000 at 8%.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q39",
        prompt = "39. Meseret begins a saving program in which she will save Birr 1000 the first year, and each subsequent year will save Birr 200 more than she did the previous year. How much will she save during the eighth year?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Birr 2400", "Birr 2200", "Birr 1360", "Birr 2600"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Arithmetic Sequences",
        explanation = "a₈ = a₁ + (8 - 1)d = 1000 + 7(200) = Birr 2400.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q40",
        prompt = "40. A ball bounces one-half the distance from which it falls. How high does it bounce up on the fifth rebound if the ball is dropped from a height of 20 m?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2.5 m", "5 m", "1.25 m", "0.625 m"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Geometric Progression",
        explanation = "Rebounds: 10 m, 5 m, 2.5 m, 1.25 m, 0.625 m (20 × (1/2)⁵ = 0.625 m).",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q41",
        prompt = "41. A contest offers a total of 18 prizes. The first prize is worth Birr 10,000, and each successive prize is worth Birr 500 less than the next higher prize. What is the total value of all the prizes?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Birr 113,500", "Birr 103,500", "Birr 105,000", "Birr 108,000"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Arithmetic Series",
        explanation = "S₁₈ = (18/2)[2(10,000) + 17(-500)] = 9(20,000 - 8,500) = 9 × 11,500 = Birr 103,500.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q42",
        prompt = "42. Based on the firm's expenditure table, the total expenditure of the firm over these items during the year 2007 is:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("474.5", "447.5", "476.5", "467.5"),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = SAT_2014_EXPENDITURE_TABLE,
        topicTag = "Data Interpretation",
        explanation = "For 2007: 258 + 110 + 2.5 + 33 + 71 = 474.5 million Birr.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q43",
        prompt = "43. What is the average amount of tax per year which the firm had to pay during the whole period?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("76.5", "114.75", "82.9", "91.8"),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = SAT_2014_EXPENDITURE_TABLE,
        topicTag = "Data Interpretation",
        explanation = "Taxes sum = 85 + 71 + 112 + 98 + 93 = 459. Mean over 5 years = 459 / 5 = 91.8 million Birr.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q44",
        prompt = "44. Total expenditure on all these items in the year 2006 was approximately what percent of the total expenditure in the year 2010?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("80.12", "78.25", "81.73", "83.71"),
        correctOptionIndex = 2, // C
        marks = 1,
        contextPassage = SAT_2014_EXPENDITURE_TABLE,
        topicTag = "Data Interpretation",
        explanation = "2006 total = 314 + 92 + 3 + 24 + 85 = 518. 2010 total = 370 + 125 + 3.8 + 42 + 93 = 633.8. Ratio = (518 / 633.8) × 100% ≈ 81.73%.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q45",
        prompt = "45. The total amount of bonus paid by the firm during the whole period is approximately what percent of the total amount of salary paid during this period?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("0.68", "0.72", "0.58", "0.62"),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = SAT_2014_EXPENDITURE_TABLE,
        topicTag = "Data Interpretation",
        explanation = "Total Bonus = 3.0 + 2.5 + 3.4 + 2.6 + 3.8 = 15.3. Total Salary = 314 + 258 + 732 + 450 + 370 = 2124. Percentage = (15.3 / 2124) × 100% ≈ 0.72%.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q46",
        prompt = "46. What is the approximate ratio between the total expenditure on interest on loans for all the years and the total expenditure on fuel and transport for all the years?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("10:29", "10:26", "10:39", "10:36"),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = SAT_2014_EXPENDITURE_TABLE,
        topicTag = "Ratios & Data Interpretation",
        explanation = "Total Interest = 24 + 33 + 28 + 31 + 42 = 158. Total Fuel & Transport = 92 + 110 + 131 + 104 + 125 = 562. Dividing both by 15.8 yields approximately 10 : 35.6 ≈ 10:36.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q47",
        prompt = "47. Let x ≠ -2, x ≠ 3 and x ≠ -4/7. Then (2/(x + 2) + 5/(x - 3)) ÷ ((7x + 4)/(2x - 6)) equals:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("(7x - 1) / ((x + 2)(7x + 4))", "2 / (x + 2)", "(7x + 4) / (x + 2)", "3 / (x - 3)"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Algebraic Expressions",
        explanation = "[2(x - 3) + 5(x + 2)] / [(x + 2)(x - 3)] × [2(x - 3) / (7x + 4)] = (7x + 4) / [(x + 2)(x - 3)] × 2(x - 3) / (7x + 4) = 2 / (x + 2).",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q48",
        prompt = "48. When the polynomial 5x⁴ - 2x³ + x² - x + 1 is divided by x² - 1, the remainder is:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("-3x + 7", "(-3x + 7) / (x² - 1)", "(x² - 1) / (-3x + 7)", "5x² - 2x + 6"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Polynomial Division",
        explanation = "Replacing x² with 1 for remainder mod (x² - 1): 5(1)² - 2(1)x + 1 - x + 1 = -3x + 7.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q49",
        prompt = "49. Given that x and y are negative numbers, compare Quantity A (x + y) and Quantity B (x - y). Which of the following is true?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The relationship cannot be determined.",
            "The two quantities are equal.",
            "Quantity B is greater than quantity A.",
            "Quantity A is greater than quantity B.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        contextPassage = "Quantitative Comparison:\nQuantity A: x + y\nQuantity B: x - y\nCondition: x < 0 and y < 0.",
        topicTag = "Quantitative Comparison",
        explanation = "Since y < 0, -y is positive, so adding -y produces a larger result than adding negative y: (x - y) - (x + y) = -2y > 0 ⇒ Quantity B > Quantity A.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q50",
        prompt = "50. Given that 2^(1.5894) = 3, compare Quantity A (2^(4.327)) and Quantity B (11). How are quantities A and B related?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The relationship cannot be determined.",
            "The two quantities are equal.",
            "Quantity B is greater than quantity A.",
            "Quantity A is greater than quantity B.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = "Quantitative Comparison:\nQuantity A: 2^(4.327)\nQuantity B: 11",
        topicTag = "Quantitative Comparison",
        explanation = "Since 2^(4.327) > 2⁴ = 16 and 16 > 11, Quantity A is strictly greater than Quantity B.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q51",
        prompt = "51. The red, green and black lollies in a packet are in the ratio 2:3:5. How many green and black lollies are there, if there are 10 red lollies?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "15 green lollies and 25 black lollies",
            "6 green lollies and 15 black lollies",
            "30 green lollies and 50 black lollies",
            "25 green lollies and 15 black lollies",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Ratios & Proportions",
        explanation = "2 parts = 10 ⇒ 1 part = 5. Green = 3 × 5 = 15; Black = 5 × 5 = 25.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q52",
        prompt = "52. At a restaurant the bill came to 82 birr. If you leave 119.72 birr, what percent tip is that?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("38", "64", "46", "31.5"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Percentages",
        explanation = "Tip amount = 119.72 - 82 = 37.72 birr. Percent tip = (37.72 / 82) × 100% = 46%.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q53",
        prompt = "53. Suppose the population of a town is given by the model p(t) = 17250 (1/2)^(t/10), where t denotes the number of years since 2000. Which of the following statements is true?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The population doubles every ten years.",
            "The population in 2000 was 8625.",
            "The population is growing by 50% every ten years.",
            "The population is halved every ten years.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Exponential Decay",
        explanation = "Each increase of t by 10 increments the exponent by 1, multiplying the population by 1/2—so it halves every 10 years.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q54",
        prompt = "54. Two six-sided dice are thrown together. What is the probability that the sum of the two numbers on top is 10?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1 / 2", "1 / 6", "1 / 12", "5 / 6"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Probability",
        explanation = "Out of 36 outcomes, those summing to 10 are (4,6), (5,5), and (6,4). P = 3 / 36 = 1 / 12.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q55",
        prompt = "55. Nine identical balls numbered 1 through 9 are placed in a bag. A ball is randomly drawn and replaced. Then, a second ball is randomly drawn. What is the probability that the first ball drawn and the second ball drawn are both even numbered?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("16 / 81", "8 / 81", "25 / 81", "20 / 81"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Probability",
        explanation = "There are 4 even numbers {2, 4, 6, 8} out of 9. With replacement, P = (4/9) × (4/9) = 16 / 81.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q56",
        prompt = "56. Mesfin bought a laptop valued Birr 7700. One year later the value of the laptop is decreased by 2/7. What is the new value of the laptop?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("4400 birr", "2200 birr", "9900 birr", "5500 birr"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Fractions & Depreciation",
        explanation = "Decrease = (2/7) × 7700 = 2200 birr. New value = 7700 - 2200 = 5500 birr.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q57",
        prompt = "57. Hamza spent 22 minutes on his English homework and 25.08 minutes on his Mathematics homework. What percent more time does Hamza spent on his Mathematics homework?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("12", "14", "28", "87"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Percent Change",
        explanation = "Difference = 25.08 - 22 = 3.08 minutes. Percent increase = (3.08 / 22) × 100% = 14%.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q58",
        prompt = "58. A student earns 13 birr per hour working for the computer center's help desk and 9.50 birr per hour working at the copy center. Because of her course load, she limits her work to 25 hours per week. She wants to earn at least 275 birr each week. Which system of linear inequalities represents this information?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "13x + 9.5y ≥ 275; x + y ≤ 25; x ≥ 0, y ≥ 0",
            "13x + 9.5y ≤ 275; x + y ≥ 25; x ≥ 0, y ≥ 0",
            "13x + 9.5y > 275; x + y ≤ 25; x ≥ 0, y ≥ 0",
            "13x + 9.5y < 275; x + y ≤ 25; x ≥ 0, y ≥ 0",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Linear Inequalities",
        explanation = "'At least 275' gives 13x + 9.5y ≥ 275, and 'limits work to 25 hours' gives x + y ≤ 25, with non-negative hours x ≥ 0, y ≥ 0.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q59",
        prompt = "59. Consider the system of linear inequalities: x - y ≤ 3 and 3x - 3y ≥ d. If the solution set of the system is empty, which of the following numbers could be the value of d?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("7", "5", "15", "8"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Systems of Inequalities",
        explanation = "Multiplying x - y ≤ 3 by 3 gives 3x - 3y ≤ 9. For 3x - 3y ≥ d to have no overlap with 3x - 3y ≤ 9, we must have d > 9. Among the choices, only d = 15 satisfies d > 9.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q60",
        prompt = "60. A Pediatrician uses the model h = 3.3a + 28.6 to estimate the height h of a boy, in inches, in terms of the boy's age a, in years, between the age of 2 and 5. Based on the model, what is the estimated increase, in inches, of the boy's height each year?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("28.6", "14.3", "4.3", "3.3"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Linear Models",
        explanation = "In the linear equation h = 3.3a + 28.6, the slope 3.3 represents the estimated height increase in inches for every 1-year increase in age a.",
    ),
)

fun createEntrance2014NatSatQuestions(): List<ExamQuestion> =
    createEntrance2014NatSatPart1() + createEntrance2014NatSatPart2()
