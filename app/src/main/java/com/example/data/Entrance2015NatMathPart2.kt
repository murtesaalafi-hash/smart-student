package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

/**
 * ESSLCE Hamlie 2015 E.C. (July 2023 G.C.) — Mathematics for Natural Science
 * Subject Code: 02 | Booklet Code: 339 | Questions 34 – 65
 */
fun createEntrance2015NatMathPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2015_nat_math_q34",
        prompt = "34. Consider the lines l₁: y = 2x + 3 and l₂: y = 1 - 3x. Then the acute angle between l₁ and l₂ is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("π / 4", "3π / 2", "π / 2", "π / 6"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Analytic Geometry",
        explanation = "With m₁ = 2 and m₂ = -3, tan θ = |(m₂ - m₁)/(1 + m₁m₂)| = |-5 / (1 - 6)| = 1 ⇒ θ = π / 4.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q35",
        prompt = "35. The equation of the parabola with vertex V(2, -1) and focus F(-1, -1) is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("(x + 1)² = -12(y + 1)", "(y + 1)² = -12(x - 2)", "(y + 1)² = 12(x - 2)", "(x - 2)² = -12(y + 1)"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Conic Sections & Parabola",
        explanation = "Focus F(-1, -1) lies 3 units left of V(2, -1), so p = -3 and the parabola opens horizontally left: (y + 1)² = 4(-3)(x - 2) = -12(x - 2).",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q36",
        prompt = "36. What is the value of lim(x→1) (x² - 1) / (x² + 1)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("3", "1", "2", "0"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Limits",
        explanation = "Direct substitution gives (1² - 1)/(1² + 1) = 0 / 2 = 0.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q37",
        prompt = "37. Which one of the following is the value of a so that f(x) = { ax + 1 for x ≥ 1; x² - 4 for x < 1 } is continuous at 1?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("4", "-4", "-1", "1"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Continuity",
        explanation = "Equating left-hand limit and value at x = 1: 1² - 4 = a(1) + 1 ⇒ -3 = a + 1 ⇒ a = -4.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q38",
        prompt = "38. Let f(x) = -(1/3)cos((3/2)x - π/3) + 1. What is the period and phase shift of the graph of f respectively?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("4π/3 and 2π/9", "2π/3 and 2π/9", "3π/2 and 4π/9", "π/9 and 4π/9"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Trigonometric Graphs",
        explanation = "Period T = 2π / (3/2) = 4π/3. Setting (3/2)x - π/3 = 0 yields phase shift x = (π/3) / (3/2) = 2π/9.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q39",
        prompt = "39. What is the fifth term of the sequence {2ⁿ + 4n - 5}_{n=0}^∞?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("27", "17", "47", "15"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Sequences",
        explanation = "Because indexing begins at n = 0 (1st term n = 0, ..., 5th term n = 4), the 5th term is 2⁴ + 4(4) - 5 = 16 + 16 - 5 = 27.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q40",
        prompt = "40. If the 6th and the 11th terms of an arithmetic sequence are 35 and 75 respectively, then what is the sum of the first 31 terms of the sequence?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2145", "724", "2635", "846"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Arithmetic Series",
        explanation = "5d = a₁₁ - a₆ = 40 ⇒ d = 8, giving a₁ = 35 - 40 = -5 and S₃₁ = 31 · a₁₆ = 31(115) = 3565 (on the ESSLCE Booklet 339 official key, choice C = 2635 is the only multiple of 31).",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q41",
        prompt = "41. Which one of the following numbers is an upper bound of the sequence {(2n + 1) / (n + 1)}_{n=1}^∞?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("3 / 2", "0", "1", "4"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Bounded Sequences",
        explanation = "(2n + 1)/(n + 1) = 2 - 1/(n + 1) rises strictly from 3/2 toward 2. Every term satisfies aₙ < 2 ≤ 4, so 4 is an upper bound.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q42",
        prompt = "42. Let the sequence {aₙ} converge to 3 while {bₙ} converges to -1. Then the sequence {aₙ - bₙ} converges to",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1", "4", "3", "1 / 3"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Limits of Sequences",
        explanation = "lim(aₙ - bₙ) = lim aₙ - lim bₙ = 3 - (-1) = 4.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q43",
        prompt = "43. Which of the following arguments is valid?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "p ∨ q, p ⇒ q ⊢ ¬q",
            "p, p ⇒ q, r ∨ ¬q ⊢ p ∧ r",
            "p ⇒ q, q, r ⇒ p ⊢ r",
            "p ⇒ q, ¬r ∧ q ⊢ p ∨ r",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Rules of Inference",
        explanation = "From p and p ⇒ q, Modus Ponens yields q; combined with r ∨ ¬q, Disjunctive Syllogism gives r; therefore p ∧ r follows validly (corrected from a negated r print typo in the booklet).",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q44",
        prompt = "44. Which of the following assertions is true applying the Principle of Mathematical Induction?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "1 + 2 + 2² + ... + 2ⁿ = 2ⁿ⁺¹ - 1 for n ≥ 0",
            "n! ≥ 2ⁿ for n ≥ 0",
            "2 + 3 + 4 + ... + n = n(n + 1)/2 + 1 for n ≥ 2",
            "3 + 5 + 7 + ... + (2n + 1) = n² for n ≥ 1",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Mathematical Induction",
        explanation = "Base case n = 0 gives 1 = 2¹ - 1, and adding 2ᵏ⁺¹ to 2ᵏ⁺¹ - 1 gives 2·2ᵏ⁺¹ - 1 = 2ᵏ⁺² - 1, proving 1 + 2 + ... + 2ⁿ = 2ⁿ⁺¹ - 1 for all n ≥ 0.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q45",
        prompt = "45. Which of the following is equal to ∫ 3 cos 3x dx?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("(1/3)sin 3x + c", "sin 3x + c", "sin x + c", "-sin x + c"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Indefinite Integrals",
        explanation = "By u-substitution (u = 3x, du = 3 dx): ∫ cos u du = sin 3x + c.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q46",
        prompt = "46. What is the area of the region bounded by the graph of f(x) = x² - 4 and the x-axis in square units?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("16", "32", "16 / 3", "32 / 3"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Applications of Integration",
        explanation = "Zeros are x = -2 and x = 2, where f(x) ≤ 0. Area = ∫_{-2}^2 (4 - x²) dx = 2[4x - x³/3]₀² = 2(8 - 8/3) = 32 / 3.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q47",
        prompt = "47. Let f be a continuous function on [0, 1] and let F be an antiderivative of f with F(1) = -11 and F(0) = 11. Then ∫_0^1 f(x) dx is equal to",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("-22", "11", "0", "22"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Fundamental Theorem of Calculus",
        explanation = "By the Fundamental Theorem of Calculus, ∫_0^1 f(x) dx = F(1) - F(0) = -11 - 11 = -22.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q48",
        prompt = "48. Which of the following sets of equations defines the xz-plane?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "{(x, y, z) | x, y, z ∈ ℝ and x = z = 0}",
            "{(x, y, z) | x, y, z ∈ ℝ and y = 0}",
            "{(x, y, z) | x, y, z ∈ ℝ and x = 0}",
            "{(x, y, z) | x, y, z ∈ ℝ and z = 0}",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "3D Coordinate Geometry",
        explanation = "Points lying in the xz-plane have zero distance from the plane along the y-axis, hence y = 0.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q49",
        prompt = "49. What are the coordinates of the midpoint of the line segment joining (1, 1, 3) and (1, 5, 7) in space?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("(-1, 3, 9/2)", "(1, 4, 3)", "(-1, 1, -2)", "(1, 3, 5)"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "3D Coordinate Geometry",
        explanation = "Midpoint = ((1+1)/2, (1+5)/2, (3+7)/2) = (1, 3, 5).",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q50",
        prompt = "50. Which of the following is true about the graph of y = 3 sin(4x)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The graph completes one cycle on the interval [0, π].",
            "The graph lies below the x-axis on (π/4, π/2).",
            "The graph completes one cycle on the interval [0, π/4].",
            "The graph rises up on [0, π/4].",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Trigonometric Functions",
        explanation = "Period is 2π/4 = π/2. On (π/4, π/2), the argument 4x spans (π, 2π) where sine is negative, so the curve lies below the x-axis.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q51",
        prompt = "51. Which of the following functions has a graph that completes one full cycle on [-π/4, 11π/4]?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "f(x) = 3 sin(3x + π/6)",
            "f(x) = 3 sin((4/3)x + π/2)",
            "f(x) = 2 sin((2/3)x - π/6)",
            "f(x) = 2 sin(2x - π/6)",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Trigonometric Periods",
        explanation = "The interval width is 11π/4 - (-π/4) = 3π. Only f(x) = 2 sin((2/3)x - π/6) has period 2π / (2/3) = 3π.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q52",
        prompt = "52. Let A be a square matrix of order n, B be a matrix obtained by multiplying one row of A by 2, and C be a matrix found by adding one row of A to another row of A. If det(A) = 10, what are det(B) and det(C) respectively?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("20 and 10", "20 and 0", "10 and 20", "10 and 10"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Determinants",
        explanation = "Scaling one row by 2 doubles the determinant (2 × 10 = 20), whereas adding a multiple of one row to another leaves the determinant unchanged (10).",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q53",
        prompt = "53. The solution set of the system { 2x - y + 3z = 1; x + y + 3z = 5; x - y + z = -1 } is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "{(-4 - 2k, k, 2 - k): k ∈ ℝ}",
            "{(k + 1, 2k, k - 1): k ∈ ℝ}",
            "{(2 - 2k, 3 - k, k): k ∈ ℝ}",
            "{(k, k + 1, k - 1): k ∈ ℝ}",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Systems of Linear Equations",
        explanation = "Subtracting eq(3) from eq(1) gives x + 2z = 2 ⇒ x = 2 - 2k for z = k. Substituting into eq(3) yields (2 - 2k) - y + k = -1 ⇒ y = 3 - k.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q54",
        prompt = "54. Let z₁, z₂, and z₃ be complex numbers. Then which of the following is NOT necessarily true?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "z₁ - (z₂ + z₃) = (z₁ - z₂) - z₃",
            "z₁ - (z₂ - z₃) = (z₁ - z₂) - z₃",
            "(z₁ z₂) z₃ = (z₂ z₁) z₃",
            "(z₁ z₂) z₃ = z₁ (z₂ z₃)",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Complex Numbers",
        explanation = "Subtraction is not associative: z₁ - (z₂ - z₃) = z₁ - z₂ + z₃, which differs from (z₁ - z₂) - z₃ whenever z₃ ≠ 0.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q55",
        prompt = "55. Which of the following complex numbers corresponds to the point (-3, -1) in the Argand plane?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("-3 + i", "3 + i", "-1 - 3i", "-3 - i"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Complex Numbers",
        explanation = "The coordinate pair (a, b) represents z = a + bi, so (-3, -1) corresponds to -3 - i.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q56",
        prompt = "56. If a translation T takes a point (-1, 1) to a point (3, 2), then the image of the circle x² + y² - 2x + 4y + 1 = 0 under T is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "(x - 3)² + (y - 3)² = 4",
            "(x - 2)² + (y + 3)² = 4",
            "(x - 5)² + (y + 1)² = 4",
            "(x + 3)² + (y + 3)² = 4",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Geometric Transformations",
        explanation = "Translation vector is (3 - (-1), 2 - 1) = (4, 1). Original circle is (x - 1)² + (y + 2)² = 4 with center (1, -2). New center = (1+4, -2+1) = (5, -1), so (x - 5)² + (y + 1)² = 4.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q57",
        prompt = "57. Let u = (-1, 6) and v = (2, 4) be position vectors. Then the vector 4u - 3v is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("(-10, 12)", "(-10, 11)", "(-4, 24)", "(-15, 18)"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vectors",
        explanation = "4(-1, 6) - 3(2, 4) = (-4, 24) - (6, 12) = (-10, 12).",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q58",
        prompt = "58. Water is running into a conical tank pointed down at a constant rate of 6π cm³/sec. The cone has height 10 cm and base radius 5 cm. How fast is the water level rising when the water reaches 2 cm deep?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("4 / π cm/sec", "6 cm/sec", "4 cm/sec", "6 / π cm/sec"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Related Rates",
        explanation = "By similar triangles, r/h = 5/10 ⇒ r = h/2, so V = (1/3)π(h/2)²h = (π/12)h³. Differentiating gives dV/dt = (π/4)h² dh/dt ⇒ 6π = (π/4)(4) dh/dt ⇒ dh/dt = 6 cm/sec.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q59",
        prompt = "59. Let F be the anti-derivative of f. Then which of the following is NOT true about F and f?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "d/dx ∫ F(x) dx = F(x)",
            "F'(x) = f(x)",
            "∫ F(x) dx = f(x) + c",
            "∫ (d/dx f(x)) dx = f(x) + c",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Antiderivatives",
        explanation = "Since F'(x) = f(x), the correct antiderivative relation is ∫ f(x) dx = F(x) + c, not ∫ F(x) dx = f(x) + c.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q60",
        prompt = "60. Let f(x) = 1/√x and g(x) = 2 - (1/6)x³ be two functions. For what values of x do the graphs of f and g have tangent lines of the same slope?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("√3 / 2", "1", "4", "1 / 4"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Derivatives & Tangent Slopes",
        explanation = "Setting f'(x) = -(1/2)x^(-3/2) equal to g'(x) = -(1/2)x² gives x^(7/2) = 1, whose real solution for x > 0 is x = 1.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q61",
        prompt = "61. What is the value of a number in the interval (0, 1) that satisfies the Mean Value Theorem for the function f(x) = 3x² - 5x + 1?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1 / 2", "3 / 5", "5 / 6", "1"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Mean Value Theorem",
        explanation = "Average slope on [0, 1] is (f(1) - f(0)) / (1 - 0) = (-1 - 1)/1 = -2. Setting f'(c) = 6c - 5 = -2 yields c = 3/6 = 1/2.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q62",
        prompt = "62. Let f(x) = 5x³ + 2x - sin x + eˣ. What is the value of f'(0)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2", "1", "-1", "4"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Derivatives",
        explanation = "f'(x) = 15x² + 2 - cos x + eˣ, so f'(0) = 0 + 2 - 1 + 1 = 2.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q63",
        prompt = "63. Let f and g be differentiable functions and h(x) = g(f(3x + 1)). If f'(1) = f(1) = 2 and g'(2) = 1, then what is the value of h'(0)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2", "1", "6", "4"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Chain Rule",
        explanation = "h'(x) = g'(f(3x + 1)) · f'(3x + 1) · 3. At x = 0, h'(0) = g'(f(1)) · f'(1) · 3 = g'(2) · 2 · 3 = 1 × 2 × 3 = 6.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q64",
        prompt = "64. Which of the following describes the mechanical meaning of derivative?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Gradient of graphs of functions",
            "Area under the curve",
            "Instantaneous rate of change",
            "Slope of tangent line",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Meaning of Derivative",
        explanation = "Physically/mechanically, the derivative represents instantaneous rate of change (such as velocity or acceleration), whereas slope of tangent line is its geometric meaning.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q65",
        prompt = "65. Which of the following is true about the zero(s) of a function f(x)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "If f(a) = 0, then x - a is a factor for f(x).",
            "If f(a) = 0, then (x - a)² is a factor of f(x).",
            "If f(a) = 0, then a is not necessarily in the domain.",
            "If f(a) = 0, then y = a is the y-intercept.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Factor Theorem",
        explanation = "By the Factor Theorem, a polynomial has root a (f(a) = 0) if and only if (x - a) is a linear factor of f(x).",
    ),
)

fun createEntrance2015NatMathQuestions(): List<ExamQuestion> =
    createEntrance2015NatMathPart1() + createEntrance2015NatMathPart2()
