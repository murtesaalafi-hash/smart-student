package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — Mathematics for Natural Science
 * Subject Code: 02 | Booklet Code: 058 | Questions 1 – 33
 */
fun createEntrance2014NatMathPart1(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_nat_math_q01",
        prompt = "1. What is the locus of all points in the plane in which the sum of the distances from two fixed points is constant?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Hyperbola", "Parabola", "Ellipse", "Circle"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Conic Sections",
        explanation = "By definition, an ellipse is the locus of all points P in a plane such that the sum of the distances from P to two fixed points (foci) is constant (2a).",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q02",
        prompt = "2. The radian measure of an angle of 120° is equal to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2π / 3", "π / 4", "π / 2", "π / 8"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Trigonometry",
        explanation = "To convert degrees to radians, multiply by π / 180°: 120° × (π / 180°) = 2π / 3.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q03",
        prompt = "3. What is the surface area of a sphere with radius 6 cm?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("24π cm²", "36π cm²", "48π cm²", "144π cm²"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Solid Geometry",
        explanation = "Surface area of a sphere is A = 4πr². With r = 6 cm, A = 4π(6)² = 144π cm².",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q04",
        prompt = "4. Which of the following is the measure of an exterior angle of a 10-sided regular polygon?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("72°", "144°", "180°", "36°"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Polygons & Plane Geometry",
        explanation = "The sum of the exterior angles of any convex polygon is 360°. For a regular 10-sided polygon (decagon), each exterior angle is 360° / 10 = 36°.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q05",
        prompt = "5. If the volume of a right circular cone is 64π cm³ and the diameter of its base is 8 cm, what is the height of the cone?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("4 cm", "12 cm", "8 cm", "3 cm"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Solid Geometry",
        explanation = "Radius r = 8 / 2 = 4 cm. Volume V = (1/3)πr²h = 64π ⇒ (1/3)(16)h = 64 ⇒ h = 192 / 16 = 12 cm.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q06",
        prompt = "6. What are the quotient and remainder respectively, when 75 is divided by 20?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("3 and 15", "4 and 5", "15 and 3", "2 and 19"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Number Theory",
        explanation = "By the division algorithm, 75 = 20 × 3 + 15, where 0 ≤ 15 < 20. Thus quotient q = 3 and remainder r = 15.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q07",
        prompt = "7. If f(x) = x² + px + 1 where f(0) and f(1) have opposite signs so that f has a root in (0, 1), then which one of the following numbers is a possible value of p?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("-3", "-2", "2", "3"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Intermediate Value Theorem & Polynomials",
        explanation = "Since f(0) = 1 > 0, opposite signs require f(1) < 0. f(1) = 1 + p + 1 = p + 2 < 0 ⇒ p < -2. Only -3 satisfies p < -2.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q08",
        prompt = "8. In rolling a fair die, what is the probability of obtaining 3 or 5?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1 / 3", "1 / 4", "1 / 6", "1 / 2"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Probability",
        explanation = "There are 6 equally likely outcomes {1, 2, 3, 4, 5, 6}, and 2 favorable outcomes {3, 5}. P(3 or 5) = 2 / 6 = 1 / 3.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q09",
        prompt = "9. Which one of the following is true?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The range of arctangent function is [-π, π].",
            "The range of arcsine function is (-∞, ∞).",
            "The domain of arccosine function is [-1, 1].",
            "The domain of arcsine function is [0, π].",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Inverse Trigonometric Functions",
        explanation = "The range of cos(x) is [-1, 1], so the domain of its inverse arccos(x) is [-1, 1]. (Range of arctan is (-π/2, π/2); range of arcsin is [-π/2, π/2]; domain of arcsin is [-1, 1]).",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q10",
        prompt = "10. The angle of depression of the top of a flag pole from the top of a building that is 40√3 m away from the flag pole is 30°. If the height of the flag pole is 10 m, what is the height of the building?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("20√3 m", "10(4√3 + 1) m", "50 m", "40 m"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Trigonometry Applications",
        explanation = "Height difference Δh = 40√3 × tan(30°) = 40√3 × (1/√3) = 40 m. Building height = 10 m + 40 m = 50 m.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q11",
        prompt = "11. Let R = {(x, y) | y ≥ x² + 1 and y ≤ 5} be a relation. Then which one of the following defines the inverse of R?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "{(x, y) | x ≥ y² + 1, x ≤ 5}",
            "{(x, y) | x ≥ y² + 1, x ≥ 5}",
            "{(x, y) | x ≤ y² + 1, x ≥ 5}",
            "{(x, y) | x ≥ y² - 1, x ≤ 5}",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Relations & Functions",
        explanation = "To obtain the inverse relation R⁻¹, interchange x and y in the defining conditions: y ≥ x² + 1 and y ≤ 5 becomes x ≥ y² + 1 and x ≤ 5.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q12",
        prompt = "12. Given matrices A = [[2, 0, 5], [3, 1, 4], [0, 6, -2]] and B = [[1, 3, 0], [6, 5, 2], [9, 7, 0]]. Which one of the following is A - B?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "[[1, 3, 5], [-3, -4, 2], [9, 1, 2]]",
            "[[1, -3, -5], [-3, -4, 2], [9, 1, 2]]",
            "[[1, 3, 5], [-3, -4, -2], [-9, 1, 2]]",
            "[[1, -3, 5], [-3, -4, 2], [-9, -1, -2]]",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Matrices",
        explanation = "Subtract corresponding entries of B from A: Row 1 = (1, -3, 5), Row 2 = (-3, -4, 2), Row 3 = (-9, -1, -2).",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q13",
        prompt = "13. In order to find point P in space one can start from the origin O(0, 0, 0); move 5 units in the direction of negative x-axis, then move 5 units in the direction of positive y-axis and finally move 5 units in the direction of negative z-axis. Which one of the following is the ordered triple represented by point P?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("(5, 5, 5)", "(-5, 5, -5)", "(5, -5, 5)", "(-5, -5, 5)"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "3D Coordinates",
        explanation = "Moving 5 units in -x gives x = -5; 5 units in +y gives y = +5; 5 units in -z gives z = -5. Thus P = (-5, 5, -5).",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q14",
        prompt = "14. Which one of the following quantities represents a vector?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Weight of an object", "Speed of a motorbike", "Volume of a box", "The width of your bedroom"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vectors & Scalars",
        explanation = "Weight is the gravitational force acting downward on an object (both magnitude and direction), so it is a vector. Speed, volume, and width are scalar quantities.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q15",
        prompt = "15. Which one of the following is the derivative of f(x) = tan x + 3ˣ?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("sec²x + 3ˣ ln x", "-csc²x + 3ˣ ln x", "-tan x + 3ˣ ln x", "sec²x + 3ˣ"),
        correctOptionIndex = 0, // A (intended answer key in booklet; booklet printed ln x typo for ln 3)
        marks = 1,
        topicTag = "Differential Calculus",
        explanation = "d/dx(tan x) = sec²x and d/dx(3ˣ) = 3ˣ ln 3. Option A matches the intended derivative structure sec²x + 3ˣ ln 3 (printed with a typographical 'ln x' in the original exam booklet).",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q16",
        prompt = "16. Which one of the following points is inside the sphere with equation x² + y² + z² = 5?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("(1, -2, 2)", "(1, 1, 1)", "(1, 2, 3)", "(0, -2, 3)"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "3D Analytic Geometry",
        explanation = "A point is inside the sphere if x² + y² + z² < 5. Testing (1, 1, 1): 1² + 1² + 1² = 3 < 5, whereas the others give 9, 14, and 13.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q17",
        prompt = "17. Which one of the following gives the polar form of the complex number z = 2 - 2√3i?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "4(cos(5π/3) + i sin(5π/3))",
            "4(cos(π/4) + i sin(π/4))",
            "4(cos(3π/4) + i sin(3π/4))",
            "4(cos(π/3) + i sin(π/3))",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Complex Numbers",
        explanation = "Modulus r = √(2² + (-2√3)²) = √(4 + 12) = 4. In Quadrant IV, cos θ = 2/4 = 1/2 and sin θ = -√3/2 ⇒ θ = 5π/3.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q18",
        prompt = "18. If a = (4, 3, 2) and b = (1, 2, -3) are two vectors in space, then which one of the following is NOT correct?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "a + b = (5, 5, -1)",
            "a + 2b = (6, 7, -4)",
            "b - a = (-3, -1, -5)",
            "a - 2b = (2, 1, 8)",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vectors in Space",
        explanation = "a - 2b = (4 - 2(1), 3 - 2(2), 2 - 2(-3)) = (2, -1, 8), not (2, 1, 8). Thus option D is incorrect.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q19",
        prompt = "19. What is the product of the two complex numbers z = 2 - 3i and w = 5 + 2i?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("16 + 11i", "4 - 11i", "16 - 11i", "29"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Complex Numbers",
        explanation = "(2 - 3i)(5 + 2i) = 10 + 4i - 15i - 6i² = 10 - 11i + 6 = 16 - 11i.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q20",
        prompt = "20. Which of the following is true about the Arithmetic Mean of a given data?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It is affected by extreme values",
            "There can be two means for a given data",
            "It can also be used for qualitative data",
            "It can be obtained even in the absence of some of the values in the data",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Statistics",
        explanation = "The arithmetic mean uses every value in a numerical data set, so outliers (extreme values) shift it significantly. A data set has only one mean and must be quantitative.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q21",
        prompt = "21. In ΔABC, if AB = 10 units, BC = 14 units and AC = 8 units, then the area of the triangle is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("10√6 square unit", "16√6 square unit", "16√3 square unit", "16√2 square unit"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Triangles & Heron's Formula",
        explanation = "Semi-perimeter s = (10 + 14 + 8) / 2 = 16. By Heron's formula: Area = √[16(16 - 10)(16 - 14)(16 - 8)] = √(16 × 6 × 2 × 8) = √(16 × 16 × 6) = 16√6 square units.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q22",
        prompt = "22. ∫(1/√x - e^(-3x) + 5/x²) dx is equal to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "2√x + e^(-3x)/3 + 5/x + c",
            "2√x + e^(-3x)/3 - 5/x + c",
            "2√x - e^(-3x)/3 - 5/x + c",
            "2√x - e^(-3x)/3 + 5/x + c",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Integral Calculus",
        explanation = "∫x^(-1/2) dx = 2√x; ∫(-e^(-3x)) dx = +e^(-3x)/3; ∫5x^(-2) dx = -5/x. Combining gives 2√x + e^(-3x)/3 - 5/x + c.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q23",
        prompt = "23. The graph of a certain relation R is represented by the shaded region shown on the figure below. Which one of the following pairs of sets respectively gives the domain and range of this relation?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "{x / x ≤ 2} and {y / y ≤ 6}",
            "{x / x ≤ 2} and ℝ",
            "ℝ and {y / y ≤ 2}",
            "ℝ and ℝ",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        diagramId = "e2014_nat_math_q23_region",
        topicTag = "Relations & Graphs",
        explanation = "The two boundary lines intersect at (2, 0) and bound a wedge opening indefinitely leftward (x ≤ 2). Vertically, the top boundary rises without bound as x → -∞ and the bottom boundary falls without bound as x → -∞, so the range is ℝ.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q24",
        prompt = "24. Let f be a continuous function on [a, b]. Then which of the following is NOT true?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "∫_a^b f(x)dx = -∫_b^a f(x)dx",
            "∫_a^b k·f(x)dx = k ∫_a^b f(x)dx for any constant k",
            "∫_a^b f(x)dx = ∫_a^c f(x)dx - ∫_c^b f(x)dx for any c in (a, b)",
            "∫_c^c f(x)dx = 0 for any c in (a, b)",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Definite Integrals",
        explanation = "By the additivity property of definite integrals, ∫_a^b f(x)dx = ∫_a^c f(x)dx + ∫_c^b f(x)dx (with a plus sign, not minus).",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q25",
        prompt = "25. What is the value of ∫_0^1 x e^x dx?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("-e", "e", "1", "-1"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Integration by Parts",
        explanation = "Using integration by parts (u = x, dv = e^x dx): [x e^x - e^x]_0^1 = (1·e - e) - (0 - 1) = 0 + 1 = 1.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q26",
        prompt = "26. The simplified form of the expression (6√20 - 3√45) / (3√75) is:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("√5", "√15 / 15", "1 / 5", "5"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Radicals & Surds",
        explanation = "(6(2√5) - 3(3√5)) / (3(5√3)) = (12√5 - 9√5) / (15√3) = 3√5 / (15√3) = √5 / (5√3) = √15 / 15.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q27",
        prompt = "27. Which one of the following sets is the symmetric difference, A Δ B, of the sets A = {1, 3, 5, 6, 8, 10} and B = {2, 5, 8, 11}?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("{1, 2, 3, 5, 6, 8, 10, 11}", "{2, 11}", "{1, 2, 3, 6, 10, 11}", "{1, 3, 6, 10}"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Set Theory",
        explanation = "A Δ B = (A \\ B) ∪ (B \\ A). Since A ∩ B = {5, 8}, removing 5 and 8 gives {1, 2, 3, 6, 10, 11}.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q28",
        prompt = "28. Which of the following is the variance of the data given as: 2, 3, 4, 5, 7?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2.46", "2.96", "3.06", "3.70"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Statistics & Variance",
        explanation = "Mean x̄ = (2+3+4+5+7)/5 = 4.2. Squared deviations: (-2.2)² + (-1.2)² + (-0.2)² + (0.8)² + (2.8)² = 4.84 + 1.44 + 0.04 + 0.64 + 7.84 = 14.80. Using population variance Σ(x - x̄)² / N = 14.80 / 5 = 2.96 (note: sample variance dividing by N - 1 = 4 is 3.70, while standard Grade 11 Ethiopian curriculum computes variance by dividing by N).",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q29",
        prompt = "29. Which of the following pairs of events are dependent?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Tossing two coins simultaneously and obtaining head from one and tail from the other.",
            "Drawing two cards one after the other from a well shuffled pack of cards without replacement.",
            "Drawing two balls successively from a box containing balls having the same size and shape with replacement.",
            "Any events obtaining from tossing a coin and rolling a die at the same time.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Probability",
        explanation = "Drawing cards without replacement alters the sample space and composition of the deck for the second draw, making the two draws dependent events.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q30",
        prompt = "30. If lim(x→2) f(x) = 6 and lim(x→2) g(x) = -9, then lim(x→2) ((f - g)/(2f - 7))(x) = ____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("3", "-3", "15", "-15"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Limits",
        explanation = "By limit laws: (6 - (-9)) / (2(6) - 7) = 15 / 5 = 3.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q31",
        prompt = "31. Let f and g be two functions. Which one of the following statements is true about f or g?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The line y = 0 is the tangent line to the graph of f(x) = |x| at (0, 0).",
            "If f is differentiable at a, then it is continuous at a.",
            "If f'(a) = 0, then the tangent line to the graph of f at (a, f(a)) is y = a.",
            "If f and g are differentiable at a, then f/g is differentiable at a.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Differentiability & Continuity",
        explanation = "Differentiability at a point always implies continuity at that point. (f(x)=|x| has no tangent at 0; tangent when f'(a)=0 is y=f(a); f/g fails if g(a)=0).",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q32",
        prompt = "32. What is the value of a for which the function defined by f(x) = { ax + 3 for x ≥ 1; x² - 2x + 3 for x < 1 } is continuous at 1?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1", "-1", "3", "4"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Continuity",
        explanation = "For continuity at x = 1, lim(x→1⁻) f(x) = f(1): 1² - 2(1) + 3 = a(1) + 3 ⇒ 2 = a + 3 ⇒ a = -1.",
    ),
    ExamQuestion(
        id = "ee2014_nat_math_q33",
        prompt = "33. What is the derivative of the function f(x) = (x e^x) / cos x at x = 0?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2", "-1", "1", "0"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Differential Calculus",
        explanation = "By the quotient and product rules: f'(x) = [(e^x + x e^x)cos x - x e^x(-sin x)] / cos²x. At x = 0, f'(0) = [(1 + 0)(1) - 0] / 1² = 1.",
    ),
)
