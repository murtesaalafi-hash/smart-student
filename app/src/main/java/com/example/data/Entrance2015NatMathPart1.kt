package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

/**
 * ESSLCE Hamlie 2015 E.C. (July 2023 G.C.) — Mathematics for Natural Science
 * Subject Code: 02 | Booklet Code: 339 | Questions 1 – 33
 */
fun createEntrance2015NatMathPart1(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2015_nat_math_q01",
        prompt = "1. What is the value of x that satisfies the equation 5 · (125/8)^((1/3)x² - (2/3)x) = 2?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1", "-3 / 2", "3 / 2", "4"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Exponential Equations",
        explanation = "(125/8) = (5/2)³, so the LHS becomes (5/2)^(x² - 2x) = 2/5 = (5/2)⁻¹. Equating exponents gives x² - 2x + 1 = 0 ⇒ (x - 1)² = 0 ⇒ x = 1.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q02",
        prompt = "2. The solution set of the inequality (2x - 3)(x + 5) ≤ 0 is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("(-5, 3/2)", "(-∞, -5] ∪ [3/2, ∞)", "(-∞, -3/2] ∪ [5, ∞)", "[-5, 3/2]"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Quadratic Inequalities",
        explanation = "Roots are x = -5 and x = 3/2. Because the leading coefficient 2 > 0, the product is ≤ 0 on the closed interval between the roots: [-5, 3/2].",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q03",
        prompt = "3. The histogram below shows the recorded temperature (in °C) of a certain town in Ethiopia for the first 15 days of March 2023. Which statement is true about the data represented by the histogram?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The temperature was 24°C for two days.",
            "The mode of the data is 22°C.",
            "The highest frequency is 3.",
            "For 45% of the days, the temperature was more than 19°C.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        diagramId = "e2015_nat_math_q03_hist",
        topicTag = "Histograms & Statistics",
        explanation = "Reading the bar heights (frequencies), the tallest bar reaches frequency 5 at 22°C, making 22°C the mode of the distribution.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q04",
        prompt = "4. A 20 m high building casts a shadow of 4 m; at the same time a 35 m tree casts a shadow of x m. What is the value of x?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("8 m", "11 m", "7 m", "15 m"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Similar Triangles & Proportions",
        explanation = "By similar triangles, 20 / 4 = 35 / x ⇒ 5 = 35 / x ⇒ x = 7 m.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q05",
        prompt = "5. A car started moving 9 km to the East, then moved 4 km to the North and then 12 km towards West to reach its destination. How far is the car from its starting point?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("25 km", "12 km", "4 km", "5 km"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Displacement & Pythagorean Theorem",
        explanation = "Net East-West displacement = 9 - 12 = -3 km (3 km West); North displacement = 4 km. Resultant distance = √(3² + 4²) = 5 km.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q06",
        prompt = "6. When the polynomial p(x) = 3x⁶ + 5x⁴ - 7x³ + 2kx² + 3 is divided by x + 1, the remainder is 4. What is the value of k?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("-5", "-7", "3", "6"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Remainder Theorem",
        explanation = "By the Remainder Theorem, p(-1) = 3(1) + 5(1) - 7(-1) + 2k(1) + 3 = 18 + 2k = 4 ⇒ 2k = -14 ⇒ k = -7.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q07",
        prompt = "7. The solution set of the equation 5 log₉ x - 2 log₉(x²) - log₄ 8 = -1 is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("{4}", "{3}", "{9}", "{3/2}"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Logarithmic Equations",
        explanation = "For x > 0, 5 log₉ x - 4 log₉ x = log₉ x, and log₄ 8 = 3/2. Thus log₉ x - 3/2 = -1 ⇒ log₉ x = 1/2 ⇒ x = 9^(1/2) = 3.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q08",
        prompt = "8. Which of the following statements is true about f(x) = x² - 6x + 10?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "f(x) ≥ 2 for all x in the domain of f.",
            "The line x = 1 is the axis of symmetry of the graph of f.",
            "The graph of f opens downward.",
            "The vertex of the graph of f is (3, 1).",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Quadratic Functions",
        explanation = "Completing the square yields f(x) = (x - 3)² + 1, an upward-opening parabola with axis of symmetry x = 3 and vertex (3, 1).",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q09",
        prompt = "9. What is the area of a regular hexagon inscribed in a circle of radius 6 cm?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("48√3 cm²", "54√3 cm²", "48 cm²", "36√3 cm²"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Polygons & Area",
        explanation = "An inscribed regular hexagon consists of 6 equilateral triangles of side length r = 6 cm. Total area = 6 × (√3/4)(6²) = 54√3 cm².",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q10",
        prompt = "10. Which of the following defines a prime number?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It is a number that has more than two positive factors.",
            "It is a number whose only factor is 1.",
            "It is a number that has only two positive factors.",
            "It is a number whose only factor is itself.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Number Theory",
        explanation = "A prime number is an integer greater than 1 having exactly two distinct positive divisors: 1 and itself.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q11",
        prompt = "11. Which of the following rational numbers is written in its standard form (scientific notation)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("10.1 × 10⁻²", "0.8 × 10²", "0.09 × 10⁵", "5 × 10⁵"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Scientific Notation",
        explanation = "Standard scientific notation requires a × 10ⁿ with 1 ≤ |a| < 10 and n an integer. Only 5 × 10⁵ satisfies 1 ≤ 5 < 10.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q12",
        prompt = "12. What is the value of x in the equation √(125ˣ · 5^(2x - 1)) = 25^(3x + 1)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("-5", "-5 / 7", "5", "5 / 7"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Exponential Equations",
        explanation = "Rewriting in base 5: √(5^(3x) · 5^(2x - 1)) = 5^((5x - 1)/2) = 5^(2(3x + 1)) = 5^(6x + 2). Equating exponents: (5x - 1)/2 = 6x + 2 ⇒ 5x - 1 = 12x + 4 ⇒ 7x = -5 ⇒ x = -5/7.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q13",
        prompt = "13. The solution set of the equation 3|2x - 4| = 6 - 2|1 - 5x| is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("{1/2, 5/4}", "{-1, 1/2, 5/4}", "{ }", "{-1, 1/2}"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Absolute Value Equations",
        explanation = "Rewriting as 3|2x - 4| + 2|1 - 5x| = 6, the convex sum attains its minimum at one of the vertices x = 1/5 (value 10.8) or x = 2 (value 18). Since the minimum 10.8 exceeds 6, there is no real solution: { }.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q14",
        prompt = "14. Given A = {x ∈ ℕ : x < 3} and B is the set of all possible positive factors of 13. Then which one of the following is equal to B × A?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "{(1, 1), (2, 1), (1, 13), (2, 13)}",
            "{(1, 1), (1, 2), (13, 1), (13, 2)}",
            "{(1, 1), (13, 2)}",
            "{(1, 2), (13, 1), (13, 2)}",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Set Theory & Cartesian Product",
        explanation = "A = {1, 2} and B = {1, 13}. The Cartesian product B × A pairs every b ∈ B first with every a ∈ A second: {(1, 1), (1, 2), (13, 1), (13, 2)}.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q15",
        prompt = "15. The object shown in the figure below is made of wood. Its top cover is a solid hemisphere and its bottom is a cylinder of base diameter 6 cm and height of 12 cm. From the bottom of the cylindrical part a right circular cone of height 8 cm is cut off. Thus, what is the volume of the solid in cubic centimeters?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("102π", "72π", "96π", "126π"),
        correctOptionIndex = 0, // A
        marks = 1,
        diagramId = "e2015_nat_math_q15_solid",
        topicTag = "Composite Solids",
        explanation = "With radius r = 3 cm: V = V_hemisphere + V_cylinder - V_cone = (2/3)π(3³) + π(3²)(12) - (1/3)π(3²)(8) = 18π + 108π - 24π = 102π cm³.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q16",
        prompt = "16. The domain of the function f(x) = 2x^(2/3) is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("ℝ \\ {0}", "[0, ∞)", "ℝ", "(0, 2)"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Functions & Domain",
        explanation = "Since x^(2/3) = ∛(x²) involves an odd (cube) root of a non-negative square x², it is real and well-defined for all x ∈ ℝ.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q17",
        prompt = "17. The slope of the line that makes an angle of 135° with the positive x-axis is equal to",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2", "-1", "1", "3"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Coordinate Geometry",
        explanation = "Slope m = tan θ = tan(135°) = -tan(45°) = -1.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q18",
        prompt = "18. If tan 31° = 0.81 then what is the value of tan 509°?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("0.19", "-0.81", "0.81", "-0.91"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Trigonometry",
        explanation = "509° - 360° = 149° = 180° - 31°, so tan 509° = tan(180° - 31°) = -tan 31° = -0.81.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q19",
        prompt = "19. If sin θ = -3/5 and θ is a 4th quadrant angle, then what is the value of sec θ?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("-5 / 3", "5 / 4", "5 / 3", "-5 / 4"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Trigonometry",
        explanation = "In Quadrant IV, cos θ > 0: cos θ = √(1 - (-3/5)²) = 4/5. Hence sec θ = 1 / cos θ = 5/4.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q20",
        prompt = "20. If ABCD is a parallelogram with P a midpoint of AB and Q a midpoint of CD, then which of the following is NOT necessarily true?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("ΔADQ ≅ ΔCBP", "AQ = PC", "APCD is a trapezium.", "APCQ is a rhombus."),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Plane Geometry",
        explanation = "APCQ has opposite sides AP and QC parallel and equal, so it is always a parallelogram, but adjacent sides AP and AQ need not be equal—thus APCQ is not necessarily a rhombus.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q21",
        prompt = "21. A regular pyramid has a hexagonal base whose side length is 12 cm. What is the lateral surface area of the pyramid in square centimeters if the length of each lateral edge is 10 cm?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("360", "72", "288", "720"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Solid Geometry",
        explanation = "Each lateral face is an isosceles triangle with base b = 12 cm and equal legs e = 10 cm, giving slant height l = √(10² - 6²) = 8 cm. Area of one face = (1/2)(12)(8) = 48 cm²; total lateral area for 6 faces = 6 × 48 = 288 cm².",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q22",
        prompt = "22. If [[2, -1], [a, 4]] · [[1, b], [-1, 3]] = [[3, 1], [-1, 18]], then what are the values of a and b respectively?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("3, 2", "2, -2", "-1, 2", "0, -1"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Matrix Multiplication",
        explanation = "Row 1 × Col 2 gives 2b - 3 = 1 ⇒ b = 2. Row 2 × Col 1 gives a - 4 = -1 ⇒ a = 3 (check Row 2 × Col 2: 3(2) + 12 = 18).",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q23",
        prompt = "23. Let A = [[1, -1], [0, 2], [-3, 6]]. Then Aᵀ is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "[[1, 0, -3], [-1, 2, 6]]",
            "[[1, 0], [-1, 2], [-3, 6]]",
            "[[-1, 2, 6], [1, 0, -3]]",
            "[[-1, 1], [2, 0], [6, -3]]",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Matrices & Transpose",
        explanation = "Transposing a 3 × 2 matrix turns its two columns into two rows of a 2 × 3 matrix: Row 1 = [1, 0, -3], Row 2 = [-1, 2, 6].",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q24",
        prompt = "24. On the set of Natural numbers ℕ, which one of the following propositions has a truth value True?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "(∃x)(∃y)(x - y = y - x)",
            "(∀x)(∀y(x ≠ y ⇒ x > y))",
            "(∀x)(∃y)(x - y = 5)",
            "(∀x)(∃y)(xy < x)",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Predicate Logic",
        explanation = "Taking x = 1 and y = 1 gives 1 - 1 = 1 - 1, so (∃x)(∃y)(x - y = y - x) is True. All universally quantified statements fail on ℕ.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q25",
        prompt = "25. In a certain month, a city's temperatures (10–14: 2, 15–19: 9, 20–24: 11, 25–29: 5, 30–34: 3) were recorded. Which one of the following is the cumulative frequency of the fourth class?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("22", "27", "18", "20"),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = "City Temperature Distribution:\n• Class 1 (10–14°C): f = 2\n• Class 2 (15–19°C): f = 9\n• Class 3 (20–24°C): f = 11\n• Class 4 (25–29°C): f = 5\n• Class 5 (30–34°C): f = 3",
        topicTag = "Frequency Distributions",
        explanation = "Summing frequencies through the 4th class (25–29°C): 2 + 9 + 11 + 5 = 27.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q26",
        prompt = "26. A fair die is rolled once: E₁ = even number, E₂ = prime number, E₃ = multiple of 3, E₄ = multiple of 5. Which pair of events are mutually exclusive?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("E₁ and E₃", "E₃ and E₄", "E₁ and E₂", "E₂ and E₄"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Probability",
        explanation = "E₃ = {3, 6} and E₄ = {5} share no outcomes (E₃ ∩ E₄ = ∅), so they are mutually exclusive. (E₁∩E₃={6}, E₁∩E₂={2}, E₂∩E₄={5}).",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q27",
        prompt = "27. Given the weight distribution of 40 students (40–48: 8, 49–57: 18, 58–66: 7, 67–75: 5, 76–84: 2), what is their median weight (in kg)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("54.5", "55", "56.4", "53.8"),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = "Weight Distribution of 40 Students:\n• 40–48 kg: f = 8\n• 49–57 kg: f = 18\n• 58–66 kg: f = 7\n• 67–75 kg: f = 5\n• 76–84 kg: f = 2",
        topicTag = "Grouped Data & Median",
        explanation = "N/2 = 20 lies in the 49–57 class (lower boundary L = 48.5, cf = 8, f = 18, width w = 9). Median = 48.5 + ((20 - 8)/18) × 9 = 48.5 + 6 = 54.5 kg.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q28",
        prompt = "28. A group of students (5 from grade 10, 8 from grade 11, and 2 from grade 12) is formed. If a student is chosen randomly, what is the probability that the student is either from grade 10 or grade 12?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("7 / 15", "5 / 15", "12 / 15", "1 / 7"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Probability",
        explanation = "Total students = 5 + 8 + 2 = 15. Favorable = 5 + 2 = 7. Probability = 7 / 15.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q29",
        prompt = "29. What is the equation of the hyperbola with foci F₁ = (-2, 1), F₂ = (8, 1) and conjugate axis length 8 units?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "(y + 1)²/16 - (x - 3)²/9 = 1",
            "(x - 3)²/16 - (y - 1)²/25 = 1",
            "(x - 3)²/9 - (y - 1)²/16 = 1",
            "(x - 3)²/25 - (y - 1)²/15 = 1",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Conic Sections",
        explanation = "Center is midpoint (3, 1), focal half-distance c = (8 - (-2))/2 = 5, conjugate half-axis b = 8/2 = 4 (b² = 16). Thus a² = c² - b² = 25 - 16 = 9, giving (x - 3)²/9 - (y - 1)²/16 = 1.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q30",
        prompt = "30. If the truth value of p is T, then which of the following compound propositions has a truth value T for ANY proposition q?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("¬p ⇔ (p ∨ ¬q)", "(¬p ∧ q) ⇒ q", "(p ∧ ¬p) ∧ q", "(p ⇒ q) ∧ ¬p"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Propositional Logic",
        explanation = "Since p is True, ¬p is False, so the antecedent (¬p ∧ q) is False. A conditional with a False antecedent (F ⇒ q) is always True regardless of q.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q31",
        prompt = "31. Which of the following functions is one-to-one?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "f = {(1, 5), (2, 3), (5, 4), (6, 5)}",
            "f: (0, ∞) → ℝ, f(x) = |x| - 1",
            "f: ℝ → ℝ, f(x) = x² - 1",
            "f = {(x, y): y is the mother of x}",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Functions",
        explanation = "On the positive domain (0, ∞), f(x) = |x| - 1 simplifies to x - 1, which is strictly increasing and therefore one-to-one.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q32",
        prompt = "32. If (x² + 14) / ((x + 2)(x - 1)²) = A/(x + 2) + B/(x - 1) + C/(x - 1)², then what are the values of A, B and C respectively?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1, -1, 3", "3, -2, 6", "2, -2, -5", "2, -1, 5"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Partial Fractions",
        explanation = "Evaluating x² + 14 = A(x - 1)² + B(x + 2)(x - 1) + C(x + 2): x = -2 gives 18 = 9A ⇒ A = 2; x = 1 gives 15 = 3C ⇒ C = 5; comparing x² coefficients gives 1 = A + B ⇒ B = -1.",
    ),
    ExamQuestion(
        id = "ee2015_nat_math_q33",
        prompt = "33. Which of the following is true about the intercept and symmetry of the graph of f(x) = (x³ - 3x) / (x² - 6)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The graph is symmetrical with respect to the y-axis.",
            "Its y-intercept is 3.",
            "Its x-intercepts are ±√6.",
            "The graph is symmetrical with respect to the origin.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Rational Functions & Symmetry",
        explanation = "Because f(-x) = ((-x)³ - 3(-x)) / ((-x)² - 6) = -f(x), f is an odd function and its graph is symmetric with respect to the origin.",
    ),
)
