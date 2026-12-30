package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — Mathematics for Natural Science
 * Subject Code: 02 | Booklet Code: 058 | Questions 34 – 65
 */
fun createEntrance2014NatMathPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_nat_math_q34",
        prompt = "34. Which of the following is true about bounded sequence?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Every bounded sequence is convergent.",
            "Every increasing bounded sequence converges to the greatest lower bound of the sequence.",
            "Every decreasing bounded sequence converges to the least upper bound of the sequence.",
            "Every monotone bounded sequence converges.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Sequences & Series",
        explanation = "By the Monotone Convergence Theorem, every bounded monotonic sequence converges (increasing bounded sequences converge to their LUB; decreasing bounded ones converge to their GLB).",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q35",
        prompt = "35. Suppose f is a twice continuously differentiable function and f''(3) = 5. If g(x) = f(2x + 3), then the second derivative of g at 0 is equal to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("40", "20", "5", "10"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Higher Derivatives & Chain Rule",
        explanation = "g'(x) = 2f'(2x + 3) and g''(x) = 4f''(2x + 3). At x = 0, g''(0) = 4f''(3) = 4 × 5 = 20.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q36",
        prompt = "36. If f and g are continuous functions at a, then which of the following functions may NOT be continuous at a?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2f + 3g", "f · g", "f / g", "f - 2g"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Continuity",
        explanation = "Sums, differences, scalar multiples, and products of continuous functions at a are always continuous at a. However, f/g is undefined (hence discontinuous) at a if g(a) = 0.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q37",
        prompt = "37. Let f be a continuous function on ℝ and c be a number in the domain of f. Which one of the following must be true about the function?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "An absolute maximum value of f which is attained at a critical number is also a local maximum value of f.",
            "If f''(c) = 0, then (c, f(c)) is an inflection point of f.",
            "If f(c) is a local minimum value of f, then f'(c) = 0.",
            "If c is a critical number of f, then f(c) is a local extreme value of f.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Extrema & Critical Points",
        explanation = "For a function defined on ℝ (an open domain without endpoints), every absolute maximum is automatically a local maximum. B fails for x⁴ at 0, C fails for |x| at 0, and D fails for x³ at 0.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q38",
        prompt = "38. What is the seventh term of an arithmetic sequence whose third term is -4 and common difference is 5?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("15", "-15", "16", "-16"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Arithmetic Sequences",
        explanation = "a₇ = a₃ + (7 - 3)d = -4 + 4(5) = 16.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q39",
        prompt = "39. If the perimeter of a rectangle is 120 m, what are the length l and width w of the rectangle that maximizes its area?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "l = 50 m and w = 10 m",
            "l = 30 m and w = 30 m",
            "l = 35 m and w = 25 m",
            "l = 40 m and w = 20 m",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Optimization",
        explanation = "2(l + w) = 120 ⇒ w = 60 - l. Area A(l) = l(60 - l) is maximized when A'(l) = 60 - 2l = 0, giving l = 30 m and w = 30 m.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q40",
        prompt = "40. The sum of the first 8 terms of a geometric sequence with first term 0.3 and common ratio 1/10 is equal to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "(3/10)((10⁸ - 1)/10⁸)",
            "(1/3)((10⁸ - 1)/10⁸)",
            "(1/3)((10⁸ - 1)/10⁷)",
            "(3/10)((10⁸ - 1)/10⁹)",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Geometric Series",
        explanation = "S₈ = a₁(1 - r⁸)/(1 - r) = (3/10)(1 - 1/10⁸) / (9/10) = (1/3)((10⁸ - 1)/10⁸).",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q41",
        prompt = "41. Suppose f is a continuous function on an interval [a, b] and differentiable on (a, b) with the property f(a) = f(b). Which one of the following must be true?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The function has a zero in (a, b).",
            "The function has minimum value in (a, b).",
            "The function has maximum value in (a, b).",
            "The graph of f has horizontal tangent line at (c, f(c)) for some c ∈ (a, b).",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Rolle's Theorem",
        explanation = "By Rolle's Theorem, there exists at least one c ∈ (a, b) such that f'(c) = 0, meaning the tangent line at (c, f(c)) is horizontal.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q42",
        prompt = "42. The distance from the point P(3, 4) to the line L with equation 3x + 4y - 5 = 0 is _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("5 units", "6 units", "4 units", "7 units"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Analytic Geometry",
        explanation = "d = |3(3) + 4(4) - 5| / √(3² + 4²) = |9 + 16 - 5| / 5 = 20 / 5 = 4 units.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q43",
        prompt = "43. A line segment chord in an ellipse which passes through the center and is perpendicular to the major axis is called:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Semi-major axis", "Minor axis", "Eccentricity", "Latus rectum"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Conic Sections",
        explanation = "The chord passing through the center perpendicular to the major axis is the minor axis of the ellipse.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q44",
        prompt = "44. If A is a 3 × 3 matrix with det(A) = 5, then what is the determinant of 2Aᵀ?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("10", "2 / 5", "40", "30"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Determinants",
        explanation = "For an n × n matrix A, det(kAᵀ) = kⁿ det(A). Here n = 3, so det(2Aᵀ) = 2³ × 5 = 8 × 5 = 40.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q45",
        prompt = "45. Which one of the following is the augmented matrix associated to the system of equations: 2x + y + 3z = 4; x - z = 1; -4x + y - 3 = 0?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "[[3, 2, 1 | 1], [-1, 1, -1 | 3], [-1, -4, 1 | 4]]",
            "[[3, 1, 2 | 4], [-1, 0, 1 | 1], [-4, 1, -3 | 0]]",
            "[[1, 2, 3 | 4], [-1, 1, -1 | 1], [1, -4, -1 | 3]]",
            "[[2, 1, 3 | 4], [1, 0, -1 | 1], [-4, 1, 0 | 3]]",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Linear Systems & Matrices",
        explanation = "Rewriting each equation in ax + by + cz = d form: 2x + 1y + 3z = 4, 1x + 0y - 1z = 1, and -4x + 1y + 0z = 3, matching D.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q46",
        prompt = "46. Which of the following is NOT true about argument and validity?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "An argument which is not valid is fallacy",
            "The validity of an argument can be checked by using a truth table.",
            "In a valid argument, the conclusion may be true or false whenever all the premises are true.",
            "In a valid argument if all the premises are true then the conclusion must also be true.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Mathematical Logic",
        explanation = "By definition, a valid argument never permits true premises to yield a false conclusion. Therefore option C is false.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q47",
        prompt = "47. Which one of the following compound statements has a converse with truth value False?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "If 6 is a prime integer, then 4 is an even number.",
            "If man is immortal, then the earth does not rotate around the sun.",
            "If athlete Derartu Tulu was born on October 21, 1971, then 6 is prime.",
            "If man is mortal, then the earth does not rotate around the sun.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Mathematical Logic",
        explanation = "The converse of p ⇒ q is q ⇒ p. In A, q ('4 is an even number') is True and p ('6 is prime') is False, so q ⇒ p is T ⇒ F, which is False.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q48",
        prompt = "48. The solution set of the equation given by log(x² - 3) = 2 log(x - 1) is:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("{1/2}", "{2}", "{4}", "∅"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Logarithmic Equations",
        explanation = "log(x² - 3) = log((x - 1)²) ⇒ x² - 3 = x² - 2x + 1 ⇒ 2x = 4 ⇒ x = 2. Checking domain: 2² - 3 = 1 > 0 and 2 - 1 = 1 > 0, so x = 2 is valid.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q49",
        prompt = "49. Which of the following is true about the trigonometric values of the given pairs of angles?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "tan(75°) = tan(105°)",
            "sin(75°) = cos(105°)",
            "cos(120°) = cos(60°)",
            "sin(120°) = sin(60°)",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Trigonometry",
        explanation = "Since sin(180° - θ) = sin(θ), sin(120°) = sin(60°) = √3 / 2.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q50",
        prompt = "50. Which one of the following intervals is the solution set of the inequality x² - 5x + 6 ≤ 0?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("[0, 2]", "[2, 3]", "[3, ∞)", "(-∞, 2]"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Quadratic Inequalities",
        explanation = "Factoring gives (x - 2)(x - 3) ≤ 0, which holds for 2 ≤ x ≤ 3, i.e., [2, 3].",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q51",
        prompt = "51. What are the coordinates of a point that divides the line segment with end points P(0, 1) and Q(5, 6) in the ratio 2:3 from P?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("(2, 3)", "(0, 2)", "(3, 2)", "(0, 3)"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Coordinate Geometry",
        explanation = "Using section formula with m:n = 2:3: x = (3(0) + 2(5))/(2+3) = 2, y = (3(1) + 2(6))/(2+3) = 15/5 = 3. Point is (2, 3).",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q52",
        prompt = "52. Which one of the following trigonometric values is correct?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "sin(-120°) = 0.5",
            "cos(-120°) = -0.5",
            "tan(-120°) = -1",
            "cos(-60°) = √3 / 2",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Trigonometry",
        explanation = "Cosine is an even function: cos(-120°) = cos(120°) = -cos(60°) = -0.5.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q53",
        prompt = "53. Which one of the following is an onto function from ℝ on to [0, ∞)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("f(x) = √(x²)", "f(x) = |x| + 2", "f(x) = x² + 1", "f(x) = 2ˣ"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Functions & Mappings",
        explanation = "f(x) = √(x²) = |x| has range [0, ∞), so every y ≥ 0 is achieved. Ranges of B, C, D are [2, ∞), [1, ∞), and (0, ∞) respectively.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q54",
        prompt = "54. Which one of the following is the simplified form of (4x⁴ - 64) / (2 - x) for x ≠ 2?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "4(x + 2)(x² + 4)",
            "4(x - 2)(x² - 4)",
            "-4(x + 2)(x² + 4)",
            "-4(x - 2)(x² + 4)",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Rational Expressions",
        explanation = "4(x⁴ - 16) / -(x - 2) = -4(x² + 4)(x - 2)(x + 2) / (x - 2) = -4(x + 2)(x² + 4).",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q55",
        prompt = "55. If Birr 20,000 is deposited in a bank at a rate of 12% interest compounded monthly, how long will it take to double the amount?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("7.59 years", "6 years", "5.81 years", "5 years"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Exponential Growth & Finance",
        explanation = "2 = (1 + 0.12/12)^(12t) = 1.01^(12t) ⇒ 12t = ln(2)/ln(1.01) ≈ 69.66 months ⇒ t ≈ 5.805 ≈ 5.81 years.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q56",
        prompt = "56. Which one of the following is true about the matrix A = [[1, 3, 5], [6, 4, 2], [9, 7, 0]]?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The minor of the entry 3 is 18",
            "The cofactor of the entry 5 is -6",
            "The minor of the entry 0 is 14",
            "The cofactor of the entry 1 is -14",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Matrices & Cofactors",
        explanation = "For entry 1 (a₁₁), minor M₁₁ = det([[4, 2], [7, 0]]) = 0 - 14 = -14. Since (-1)^(1+1) = +1, cofactor C₁₁ = -14. (Minor of 3 is -18; cofactor of 5 is +6; minor of 0 is -14).",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q57",
        prompt = "57. Consider the points A(-2, 1), B(3, 0), C(3, -1) and D(1, 1) in xy-plane. If u = AB and v = CD, then which one of the following is equal to u - v?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("(3, 1)", "(-7, 3)", "(-3, 1)", "(7, -3)"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "2D Vectors",
        explanation = "u = B - A = (3 - (-2), 0 - 1) = (5, -1). v = D - C = (1 - 3, 1 - (-1)) = (-2, 2). Therefore u - v = (5 - (-2), -1 - 2) = (7, -3).",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q58",
        prompt = "58. What is the point of intersection of the medians of ΔABC whose vertices are given by A(0, 0), B(6, 0) and C(0, 4)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("(2, 4/3)", "(1, 2/3)", "(9/5, 6/5)", "(6/5, 4/5)"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Coordinate Geometry",
        explanation = "The medians intersect at the centroid G = ((0+6+0)/3, (0+0+4)/3) = (2, 4/3).",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q59",
        prompt = "59. What is the image of the circle with equation (x + 2)² + (y - 2)² = 1, when it is rotated through π/6 about the origin?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "(x + (√3 - 1))² + (y - (√3 + 1))² = 1",
            "(x - (√3 + 1))² + (y + (√3 - 1))² = 1",
            "(x + (√3 + 1))² + (y - (√3 - 1))² = 1",
            "(x - (√3 - 1))² + (y + (√3 + 1))² = 1",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Transformations & Conics",
        explanation = "Center (-2, 2) rotated counter-clockwise by θ = π/6: x' = -2 cos(π/6) - 2 sin(π/6) = -√3 - 1; y' = -2 sin(π/6) + 2 cos(π/6) = -1 + √3 = √3 - 1. Image circle: (x + (√3 + 1))² + (y - (√3 - 1))² = 1.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q60",
        prompt = "60. What is the dot (scalar) product of the vectors u = i + 2j and v = -2i + 4j?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("-8", "5", "6", "7"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Vectors & Dot Product",
        explanation = "u · v = (1)(-2) + (2)(4) = -2 + 8 = 6.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q61",
        prompt = "61. ∫ (x³ + x² - x) / (x² + x - 2) dx is equal to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "x²/2 + (1/3)ln|x - 1| + (2/3)ln|x + 2| + c",
            "x²/2 - (1/3)ln|x - 1| - (2/3)ln|x + 2| + c",
            "x²/2 - (1/3)ln|x - 1| + (2/3)ln|x + 2| + c",
            "x²/2 + (1/3)ln|x - 1| - (2/3)ln|x + 2| + c",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Integration by Partial Fractions",
        explanation = "Long division gives x + x / ((x - 1)(x + 2)) = x + (1/3)/(x - 1) + (2/3)/(x + 2). Integrating term-by-term yields x²/2 + (1/3)ln|x - 1| + (2/3)ln|x + 2| + c.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q62",
        prompt = "62. If r₁ and r₂ are the roots of the equation 3x² + 9x + 16 = 0, which one of the following is true?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("r₁ + r₂ = 3", "r₁ · r₂ = -16 / 3", "r₁² + r₂² = -5 / 3", "1/r₁ + 1/r₂ = 9 / 16"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Quadratic Equations",
        explanation = "By Vieta's formulas: r₁ + r₂ = -9/3 = -3 and r₁·r₂ = 16/3. Thus r₁² + r₂² = (r₁ + r₂)² - 2r₁r₂ = (-3)² - 2(16/3) = 9 - 32/3 = -5/3.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q63",
        prompt = "63. What is the first quartile of the distribution of Mathematics marks given in the table?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("28", "26", "26.5", "27.5"),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = """
            |Distribution of Mathematics test marks out of 50:
            |• 20 – 25 : Frequency = 15 (Cumulative = 15)
            |• 26 – 31 : Frequency = 30 (Cumulative = 45)
            |• 32 – 37 : Frequency = 25 (Cumulative = 70)
            |• 38 – 43 : Frequency = 20 (Cumulative = 90)
            |• 44 – 49 : Frequency = 10 (Cumulative = 100)
        """.trimIndent(),
        topicTag = "Grouped Data & Quartiles",
        explanation = "Total frequency N = 100. Q₁ position = N/4 = 25th item, which falls in the 26–31 class (true lower boundary L = 25.5, width w = 6, cf = 15, f = 30). Q₁ = 25.5 + ((25 - 15)/30) × 6 = 25.5 + 2 = 27.5.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q64",
        prompt = "64. Let p and q be propositions. Which of the following compound statements is a tautology?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("(p ∨ q) ⇔ p", "(p ⇒ q) ⇔ p", "(p ∧ q) ⇔ p", "(p ⇒ q) ⇔ (¬p ∨ q)"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Mathematical Logic",
        explanation = "The conditional implication p ⇒ q is logically equivalent to ¬p ∨ q for all truth values of p and q, making (p ⇒ q) ⇔ (¬p ∨ q) a tautology.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q65",
        prompt = "65. Which one of the following is NOT true about the graph of f(x) = 5 + |x| / (x + 1)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "y = 5 + x is its oblique asymptote.",
            "y = 6 is its horizontal asymptote of f.",
            "y = 4 is its horizontal asymptote.",
            "x = -1 is its vertical asymptote of f.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Rational Functions & Asymptotes",
        explanation = "As x → +∞, f(x) → 5 + 1 = 6; as x → -∞, f(x) → 5 - 1 = 4; and x = -1 is a vertical asymptote. Since degree of numerator equals degree of denominator, there is no oblique asymptote.",
    ),
)

fun createEntrance2014NatMathQuestions(): List<ExamQuestion> =
    createEntrance2014NatMathPart1() + createEntrance2014NatMathPart2()
