package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val MATH_2015_SOC_AGE_TABLE =
    "Age Distribution of Grade 12 Students (N = 30, Q34):\n" +
        "17–19 years : f = 10 (midpoint 18)\n" +
        "20–22 years : f = 11 (midpoint 21)\n" +
        "23–25 years : f = 6  (midpoint 24)\n" +
        "26–28 years : f = 3  (midpoint 27)"

private const val MATH_2015_SOC_DIST_TABLE =
    "Car Distance Traveled vs. Time (Q51):\n" +
        "Time (hours):     1   | 2   | 3   | 4   | 5\n" +
        "Distance (km):    30  | 50  | 60  | 80  | 120"

private const val MATH_2015_SOC_MORTGAGE_CONSTANTS =
    "Provided Monthly Annuity Constants (Q57):\n" +
        "0.005 / (1 − 1.005⁻¹⁸⁰) = 0.002963\n" +
        "0.006 / (1 − 1.006⁻¹⁸⁰) = 0.003656\n" +
        "0.005 / (1 − 1.005⁻⁹⁰)  = 0.001808\n" +
        "0.006 / (1 − 1.006⁻⁹⁰)  = 0.002498"

private const val MATH_2015_SOC_CLASSES_TABLE =
    "Class Test Scores Out of 20 (Q61):\n" +
        "Class P : Mean = 16 | Std Dev = 3.05\n" +
        "Class Q : Mean = 16 | Std Dev = 2.62\n" +
        "Class R : Mean = 16 | Std Dev = 3.05\n" +
        "Class S : Mean = 16 | Std Dev = 3.02"

private const val MATH_2015_SOC_QUARTILE_TABLE =
    "Quartiles of Data Sets X and Y (Q64):\n" +
        "Data Set X : Q₁ = 5, Q₃ = 9\n" +
        "Data Set Y : Q₁ = 3, Q₃ = 6"

/**
 * ESSLCE Hamlie 2015 E.C. (July 2023) — Mathematics for Social Science (Part 2: Q34 – Q65)
 * Subject Code: 10 | Booklet Code: 391
 */
fun createEntrance2015SocMathPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2015_soc_math_q34",
        prompt = "34. Using the age distribution table of Grade 12 students, which one of the following is the mean age in years?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("20.2", "22.2", "23.2", "21.2"),
        correctOptionIndex = 3,
        marks = 1,
        contextPassage = MATH_2015_SOC_AGE_TABLE,
        topicTag = "Statistics • Grouped Mean",
        explanation = "Σf·x = 10(18) + 11(21) + 6(24) + 3(27) = 180 + 231 + 144 + 81 = 636. Mean = 636 ÷ 30 = 21.2 years.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q35",
        prompt = "35. Let p, q, and r be propositions. If [(p ⇒ q) ∧ r] ⇒ q is False, then the converse of which proposition has truth value True?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("p ⇒ ¬q", "p ⇒ r", "r ⇒ q", "q ⇒ ¬p"),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Mathematical Logic • Conditionals",
        explanation = "For [(p ⇒ q) ∧ r] ⇒ q to be False, q must be False and both (p ⇒ q) and r must be True (so r = T, p = F, q = F). Checking converses: the converse of r ⇒ q is q ⇒ r, which is F ⇒ T = True.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q36",
        prompt = "36. Which one of the following is the converse of \"If life in Ethiopia was simpler, then people in Ethiopia would not go to other nations\"?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "If life in Ethiopia was simpler, then people in Ethiopia would go to other nations.",
            "If life in Ethiopia was not simpler, then people in Ethiopia would go to other nations.",
            "If people of Ethiopia would go to other nations, then life in Ethiopia was not simpler.",
            "If people of Ethiopia would not go to other nations, then life in Ethiopia was simpler.",
        ),
        correctOptionIndex = 3,
        marks = 1,
        topicTag = "Mathematical Logic • Converse",
        explanation = "Swapping antecedent and consequent of p ⇒ q forms the converse q ⇒ p.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q37",
        prompt = "37. Which one of the following is true about addition of complex numbers?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "(a + bi) + (b + bi)i = (a + b) + (a + b)i",
            "(x + yi) + x(i)⁵ − y(i)¹⁰ = (x + y) + (x + y)i",
            "(3 + 12i) + (−7 − √169)i = −4 + i",
            "(5i + 9i)i² = 14i",
        ),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Complex Numbers • Powers of i",
        explanation = "Since i⁵ = i and i¹⁰ = i² = −1: (x + yi) + xi − y(−1) = (x + y) + (x + y)i.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q38",
        prompt = "38. Which one of the following is true about the product of two complex numbers?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "(x + yi)(x − yi) = (x² − y²) + (2xy)i",
            "(√5 − 2i)(−√7 + 3i) = (6 − √35) + (3√5 + 2√7)i",
            "(√3 − i)(4 + i√3) = −9 − 4i",
            "(a − bi)(−a − bi) = (a² + b²)",
        ),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Complex Numbers • Multiplication",
        explanation = "(√5 − 2i)(−√7 + 3i) = −√35 + 3√5i + 2√7i − 6i² = (6 − √35) + (3√5 + 2√7)i.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q39",
        prompt = "39. Using Cramer's rule on the system:\n   3x + y − z = 1\n   2x − y + 2z = 2\n   −x + y + z = −1\nwhich formula correctly gives a variable?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "x = det([[3, 1, 1], [2, -1, 2], [-1, 1, -1]]) / det([[3, 1, -2], [2, -1, 2], [-1, 1, 1]])",
            "z = det([[1, 1, 3], [2, -1, 2], [-1, 1, -1]]) / det([[3, 1, -2], [2, -1, 2], [-1, 1, 1]])",
            "y = det([[3, 1, -1], [2, -1, 2], [-1, 1, 1]]) / det([[3, 1, -2], [2, -1, 2], [-1, 1, 1]])",
            "x = det([[1, 1, -1], [2, -1, 2], [-1, 1, 1]]) / det([[3, 1, -1], [2, -1, 2], [-1, 1, 1]])",
        ),
        correctOptionIndex = 3,
        marks = 1,
        topicTag = "Matrices • Cramer's Rule",
        explanation = "For Cramer's Rule x = Dx / D, the denominator D uses the exact coefficient matrix [[3, 1, −1], [2, −1, 2], [−1, 1, 1]], and Dx replaces column 1 with the RHS constants [1, 2, −1].",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q40",
        prompt = "40. A man deposited Birr 5,000 in a bank with an annual interest rate of 14% compounded semi-annually. Approximately what is the total interest earned at the end of the second year?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Birr 6,554", "Birr 1,554", "Birr 5,554", "Birr 1,654"),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Business Math • Compound Interest",
        explanation = "Rate per 6 months = 7%, periods = 4. Amount = 5,000(1.07)⁴ ≈ 6,553.98. Interest earned = 6,553.98 − 5,000 ≈ Birr 1,554.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q41",
        prompt = "41. Which system of linear inequalities has the shaded region shown on the coordinate plane as its solution?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "−x − y ≤ −3 and x + 4y ≥ 2",
            "x + y ≤ 3 and x + 4y ≥ 2",
            "−x − y ≥ −3 and x + 4y ≤ 2",
            "x + y ≥ −3 and x + 4y ≥ 2",
        ),
        correctOptionIndex = 0,
        marks = 1,
        topicTag = "Linear Programming • Feasible Region",
        explanation = "Boundary lines pass through (0, 3)/(3, 0) (x + y = 3) and (2, 0)/(0, 0.5) (x + 4y = 2). The shaded region lies above both lines: x + y ≥ 3 (equivalently −x − y ≤ −3) and x + 4y ≥ 2.",
        diagramId = "e2015_soc_math_q41_ineq",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q42",
        prompt = "42. Which one of the following statements is true?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "1 + 3 + 5 + 7 + ... = ∑_{k=1}^∞ (2k + 1), k ∈ ℕ",
            "(x₁ + ... + xₙ) + (y₁ + ... + yₙ) = ∑_{j=1}^{2n} (xⱼ + yⱼ), n ∈ ℕ",
            "2y₁ + 2y₂ + ... + 2y_k = ∑_{i=1}^{2k} yᵢ, k ∈ ℕ",
            "1 + 16 + 81 + 256 + ... = ∑_{n=0}^∞ (1 + n)⁴",
        ),
        correctOptionIndex = 3,
        marks = 1,
        topicTag = "Sequences & Sigma Notation",
        explanation = "For n = 0, 1, 2, 3, ..., (1 + n)⁴ gives 1⁴ = 1, 2⁴ = 16, 3⁴ = 81, 4⁴ = 256, matching 1 + 16 + 81 + 256 + ....",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q43",
        prompt = "43. What is the minimum value of the objective function Z = 2x − 5y subject to 3x + 2y ≤ 6, 2x + 5y ≤ 10, x ≥ 0, and y ≥ 0?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("−150/11", "4", "−10", "0"),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Linear Programming • Optimization",
        explanation = "Feasible vertices are (0, 0) → 0, (2, 0) → 4, (0, 2) → −10, and (10/11, 18/11) → −70/11. Minimum value is Z = −10 at (0, 2).",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q44",
        prompt = "44. Which one of the following geometric series is convergent?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "∑_{n=1}^∞ (−3)ⁿ",
            "∑_{n=1}^∞ (1/2)ⁿ",
            "∑_{n=1}^∞ (1/10)^(−n)",
            "∑_{n=1}^∞ (√3)ⁿ",
        ),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Infinite Geometric Series",
        explanation = "A geometric series ∑ rⁿ converges if and only if |r| < 1. Only r = 1/2 satisfies |r| < 1.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q45",
        prompt = "45. A woman wants to buy a car costing Birr 1,100,000. She paid Birr 870,000 up front and agreed to pay Birr 10,000 per month on the remaining balance at 0% interest. How many months will it take to pay off the balance?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Twenty three months", "Seventeen months", "Thirteen months", "Seven months"),
        correctOptionIndex = 0,
        marks = 1,
        topicTag = "Business Math • Installments",
        explanation = "Remaining balance = 1,100,000 − 870,000 = Birr 230,000. At Birr 10,000/month, it takes 230,000 ÷ 10,000 = 23 months.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q46",
        prompt = "46. If f(x) = √(1 − x²), g(x) = x/(x − 1), and h(x) = sin x, which one of the following is true?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The function f + g is continuous on [−1, 1].",
            "The function h − g is continuous on [−1, 1].",
            "The function 3g is continuous on the interval where g is continuous.",
            "The function hg is continuous on the interval (−∞, 1].",
        ),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Limits & Continuity",
        explanation = "g is discontinuous at x = 1, ruling out A, B, and D. Scaling by constant 3 preserves the exact continuity set (−∞, 1) ∪ (1, ∞) of g.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q47",
        prompt = "47. Which one of the following limit values is correct?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "lim(x → 2) (x³ − 8)/(2 − x) = 12",
            "lim(x → 1) (1 − x²)/(x − 1) = −2",
            "lim(x → 10) 2ˣ = 100",
            "lim(x → √5) (x² − 5)/(x⁴ − 25) = 1/5",
        ),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Limits • Indeterminate Forms",
        explanation = "(1 − x²)/(x − 1) = −(x + 1)(x − 1)/(x − 1) = −(x + 1) → −2 as x → 1.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q48",
        prompt = "48. Let f(x) = (x + 7)/(x² + 9x + 14), g(x) = cos x / √x, h(x) = √((5x − 1)/(x − 3)), and m(x) = (sin x cos x)/x. Which result is correct?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "lim(x → 0) m(x) = 0",
            "lim(x → −7) f(x) = −1/5",
            "lim(x → 3⁺) h(x) = √15",
            "lim(x → 0⁺) g(x) = 1",
        ),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Limits • Algebraic Simplification",
        explanation = "Factoring denominator x² + 9x + 14 = (x + 7)(x + 2) leaves 1/(x + 2), which approaches 1/(−7 + 2) = −1/5 as x → −7.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q49",
        prompt = "49. Which one of the following is the correct definition of continuity of a function on the given interval?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "If h is continuous on (a, b), then lim(x → k) h(x) = h(k) ∀k ∈ [a, b].",
            "If g is continuous on (a, b], then g is continuous on (a, b) and continuous from the right of b.",
            "If m is continuous on [a, ∞), then m is continuous on (a, ∞) and continuous from the right of a.",
            "If f is continuous on [a, b], then f is two-sided continuous for every point c in [a, b].",
        ),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Limits & Continuity • Intervals",
        explanation = "Continuity on a left-closed ray [a, ∞) requires continuity on the open interior (a, ∞) together with right-hand continuity at endpoint a.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q50",
        prompt = "50. Which one of the following is NOT true about the derivative of a function?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The derivative of a function at a point is equal to the area of the region enclosed by the graph and the coordinate axes.",
            "The derivative of f at x₀ is the instantaneous rate of change of f(x) at (x₀, f(x₀)).",
            "The derivative of g at t is the limit of (g(x) − g(t))/(x − t) as x → t.",
            "The derivative of f at x is the slope of the tangent line at (x, f(x)).",
        ),
        correctOptionIndex = 0,
        marks = 1,
        topicTag = "Derivatives • Concepts",
        explanation = "Area under a curve corresponds to the definite integral, not the derivative (slope / instantaneous rate of change).",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q51",
        prompt = "51. Based on the table of car distance vs. time, which time interval has the maximum average rate of change of distance with respect to time?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "t = 1 hour and t = 2 hours",
            "t = 2 hours and t = 3 hours",
            "t = 3 hours and t = 4 hours",
            "t = 4 hours and t = 5 hours",
        ),
        correctOptionIndex = 3,
        marks = 1,
        contextPassage = MATH_2015_SOC_DIST_TABLE,
        topicTag = "Calculus • Average Rate of Change",
        explanation = "Average speeds on the consecutive 1-hour intervals are 20, 10, 20, and 40 km/h respectively; the maximum is 40 km/h between t = 4 and t = 5 hours.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q52",
        prompt = "52. If f(x) = x⁷ − 10x⁵ + x³ and g(x) = e^(−2x), which one of the following is true?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "f^(n)(x) = 0, ∀n ≥ 6",
            "g^(n)(x) = (−1)ⁿ 2ⁿ e^(−2x), ∀n ∈ ℕ",
            "(½ f)^(n)(x) = 0, ∀n ≥ 6",
            "(−g)^(n)(x) = (−1)ⁿ 2^(n+1) e^(−2x), ∀n ∈ ℕ",
        ),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Higher-Order Derivatives",
        explanation = "Differentiating e^(−2x) n times multiplies by (−2)ⁿ = (−1)ⁿ 2ⁿ. (For degree-7 polynomial f, f^(6) and f^(7) are non-zero.)",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q53",
        prompt = "53. If a rectangular region of length x and width y has an area of 64 m², what values of x and y minimize its perimeter?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("x = 16, y = 4", "x = 8, y = 8", "x = 64, y = 1", "x = 32, y = 2"),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Calculus • Optimization",
        explanation = "P(x) = 2(x + 64/x) has P'(x) = 2(1 − 64/x²) = 0 at x = 8 m, yielding a square with y = 8 m.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q54",
        prompt = "54. Which one of the following is true about the zeros of a function?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The zero of a function f is f(0).",
            "If h(x) = (x³ − 27)/(x − 3), then 3 is a zero of h.",
            "g(x) = √(1 − x²) + 1 − x² and h(x) = 1 / √(1 − x²) have identical zeros.",
            "The zeros of a function f and cf (for constant c ≠ 0) are identical, if they exist.",
        ),
        correctOptionIndex = 3,
        marks = 1,
        topicTag = "Functions • Zeros",
        explanation = "For any constant c ≠ 0, c·f(x) = 0 if and only if f(x) = 0, so f and cf share the exact same zeros.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q55",
        prompt = "55. Which one of the following is true about the derivatives of the given functions?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "d/dx(x sin x) = cos x − x sin x",
            "d/dx((x − ln x)/x⁴) = (−4x² + x − 1 + 4x ln x)/x⁶",
            "If f(x) = cos x / (1 + sin x), then f'(π) = 0",
            "If h(x) = ∛x eˣ, then h'(27) = (82/27) e²⁷",
        ),
        correctOptionIndex = 3,
        marks = 1,
        topicTag = "Derivatives • Product & Quotient Rules",
        explanation = "h'(x) = (1/(3 x^(2/3)) + x^(1/3)) eˣ. At x = 27: h'(27) = (1/(3×9) + 3) e²⁷ = (1/27 + 81/27) e²⁷ = (82/27) e²⁷.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q56",
        prompt = "56. What is the equation of the tangent line to the graph of f(x) = x³ − 3x² + x + 1 at (1, 0)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("y = 2x + 2", "y = −2x − 2", "y = −2x + 2", "y = 2x − 2"),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Derivatives • Tangent Line",
        explanation = "f'(x) = 3x² − 6x + 1 ⇒ f'(1) = 3 − 6 + 1 = −2. Line through (1, 0): y − 0 = −2(x − 1) ⇒ y = −2x + 2.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q57",
        prompt = "57. A man purchased a house for Birr 3,550,000 and made a 20% down payment. The mortgage charges 8% annual interest over 15 years. Using the provided annuity table constants, what is his monthly payment?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Birr 8,414.92", "Birr 5,134.72", "Birr 10,383.04", "Birr 7,094.32"),
        correctOptionIndex = 2,
        marks = 1,
        contextPassage = MATH_2015_SOC_MORTGAGE_CONSTANTS,
        topicTag = "Business Math • Mortgage Payments",
        explanation = "Financed principal P = 3,550,000 × 0.80 = Birr 2,840,000. Using the 180-month factor 0.003656 listed in the exam table gives 2,840,000 × 0.003656 = Birr 10,383.04.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q58",
        prompt = "58. Which one of the following is true about integration and differentiation?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Integral of a function is an antiderivative of its derivative.",
            "The process of finding f(x) from ∫f(x) dx is called integration.",
            "Integration is the reverse process of differentiation.",
            "Any continuous function has only one antiderivative.",
        ),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Integration • Concepts",
        explanation = "Indefinite integration reverses differentiation (up to an arbitrary constant C).",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q59",
        prompt = "59. Which one of the following financial statements is true?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "If an egg's price drops from Birr 13.00 to Birr 11.25, the percent decrease is 0.142%.",
            "Buying 20 kg of sugar for Birr 2,000 and selling at Birr 85/kg gives a 30% decrease.",
            "A shop owner offered 75 T-shirts at Birr 325 each after buying all 75 for Birr 25,000, making a 2.5% price decrease.",
            "Earning Birr 175 commission/service for 13 services and getting Birr 2,000 gives a 10% income decrease.",
        ),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Business Math • Percent Change",
        explanation = "Total selling price = 75 × 325 = Birr 24,375 vs. Birr 25,000 cost. Decrease = 625 / 25,000 = 0.025 = 2.5%.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q60",
        prompt = "60. Which one of the following integrals of trigonometric functions is true?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "∫ sin(2x) dx = ½ cos(2x) + C",
            "∫ 10 cos(10x) dx = −sin(10x) + C",
            "∫ 5(cos 7x + 3) dx = −(5/7) sin 7x + C",
            "∫ cos(−5x) dx = (1/5) sin(5x) + C",
        ),
        correctOptionIndex = 3,
        marks = 1,
        topicTag = "Integration • Trigonometric Integrals",
        explanation = "Since cos(−5x) = cos(5x) (even function), ∫cos(−5x) dx = ∫cos(5x) dx = (1/5) sin(5x) + C.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q61",
        prompt = "61. Based on the mean and standard deviation table for Classes P, Q, R, and S, which statement is true?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The most consistent test result is class P students' result.",
            "Test result of class Q students is highly variable.",
            "Test result of class P students is more consistent than class R students.",
            "Test result of class S students is more consistent than class R students.",
        ),
        correctOptionIndex = 3,
        marks = 1,
        contextPassage = MATH_2015_SOC_CLASSES_TABLE,
        topicTag = "Statistics • Consistency",
        explanation = "All four classes share mean 16, so smaller standard deviation means higher consistency. Class S (SD = 3.02) is more consistent than Class R (SD = 3.05).",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q62",
        prompt = "62. What is the area (in square units) of the regions bounded by f(x) = 2x + 1, y = 0, x = −1, and x = 4?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("41", "20.5", "40", "21.5"),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Integration • Area Under Curve",
        explanation = "2x + 1 crosses zero at x = −½. Below x-axis on [−1, −½]: ½ × ½ × 1 = 0.25. Above x-axis on [−½, 4]: ½ × 4.5 × 9 = 20.25. Total area = 0.25 + 20.25 = 20.5.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q63",
        prompt = "63. What is the area (in square units) enclosed by f(x) = x² − 4x + 3, the x-axis, x = −1, and x = 3?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("8", "12", "5", "17"),
        correctOptionIndex = 0,
        marks = 1,
        topicTag = "Integration • Definite Integrals",
        explanation = "Roots are x = 1, 3. On [−1, 1], f(x) ≥ 0: ∫₋₁¹ (x² − 4x + 3) dx = 20/3. On [1, 3], f(x) ≤ 0: ∫₁³ −(x² − 4x + 3) dx = 4/3. Total area = 24/3 = 8.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q64",
        prompt = "64. Using the quartile table for data sets X and Y, which of the following is true?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Data X possesses higher variability than data Y.",
            "Data Y possesses higher variability than data X.",
            "The interquartile range of data X is 7.",
            "The interquartile range of data Y is 4.5.",
        ),
        correctOptionIndex = 0,
        marks = 1,
        contextPassage = MATH_2015_SOC_QUARTILE_TABLE,
        topicTag = "Statistics • Interquartile Range",
        explanation = "IQR(X) = Q₃ − Q₁ = 9 − 5 = 4, whereas IQR(Y) = 6 − 3 = 3. Thus Data X has greater quartile variability than Data Y.",
    ),
    ExamQuestion(
        id = "ee2015_soc_math_q65",
        prompt = "65. The weights (in kg) of 10 students are: 61, 49, 52, 68, 61, 55, 64, 63, 67, 60. Which one of the following statements is NOT true?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Mean deviation about the mean of the data is 4.8",
            "Mean deviation about the median of the data is 4.6",
            "Mean deviation about the mode of the data is 4.6",
            "Mean deviation about the mean of the data is 4.7",
        ),
        correctOptionIndex = 3,
        marks = 1,
        topicTag = "Statistics • Mean Deviation",
        explanation = "Mean = 600/10 = 60, so Σ|x − 60|/10 = 48/10 = 4.8 (making option D, claiming 4.7, false). Both median and mode equal 61, giving Σ|x − 61|/10 = 46/10 = 4.6.",
    ),
)

fun createEntrance2015SocMathQuestions(): List<ExamQuestion> =
    createEntrance2015SocMathPart1() + createEntrance2015SocMathPart2()
