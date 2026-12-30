package com.example.data

import com.example.model.*

object MathematicsGrade12Course {

    fun createNaturalScienceCourse(): Course = Course(
        id = "course_g12_math",
        title = "Mathematics",
        subject = "Mathematics",
        levelBadge = "Grade 12 • Natural Sci",
        grade = GradeLevel.GRADE_12,
        description = "Complete 9-unit Grade 12 Mathematics curriculum: Algebra/Sequences & Series, Limits & Continuity, Differential Calculus & Applications, Integral Calculus, 3D Vectors, Proofs, Statistics & Business Math.",
        instructor = "Dr. Selamawit Tadesse",
        durationText = "16h 10m",
        totalLessonsLabel = "9 Units • 48 Lessons",
        rating = 4.9,
        progressPercent = 0,
        isEnrolled = true,
        isFavorite = false,
        isDownloaded = true,
        theme = SubjectTheme.MATH,
        stream = AcademicStream.NATURAL_SCIENCE,
        curriculumOrder = 1,
        coverTag = "9 Units • ∫ f(x)dx & lim",
        overviewSummary = "Covers all 9 curriculum units for Grade 12 Mathematics plus Extreme Series exam drills: Foundations/Sequences & Series, Geometry/Limits & Continuity, Functions/Differential Calculus, Trigonometry/Applications, Integration, 3D Vectors, Proofs, Statistics, and Optimization.",
        lessons = listOf(
            // Preserve IDs m_l1..m_l4 while spanning complete Grade 12 textbook units!
            CourseLesson(
                id = "m_l1",
                number = 1,
                unitTitle = "Unit 1 • Sequences & Series",
                title = "Sequences, Arithmetic/Geometric Series & Algebra",
                subtitle = "AP/GP Terms, Sigma Sums Σ, Infinite Convergence & Algebra Basics",
                objectives = listOf(
                    "Identify arithmetic (d) and geometric (r) sequences and write nth-term formulas",
                    "Compute finite sums Sn and infinite geometric sums S∞ = a₁/(1−r) when |r| < 1",
                    "Solve algebraic equations, discriminants, and convergent series applications",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Σ aₙ = a₁/(1-r)",
                lessonText = TextbookBookRepository.unitFullText("mathematics_g12", 1, "A sequence is a function from natural numbers to real numbers. In an Arithmetic Progression (AP), consecutive terms differ by common difference d: aₙ = a₁ + (n−1)d and sum Sₙ = (n/2)(a₁ + aₙ). In a Geometric Progression (GP), consecutive terms share constant ratio r: gₙ = g₁ rⁿ⁻¹ and Sₙ = g₁(1 − rⁿ)/(1 − r). Whenever |r| < 1, an infinite geometric series converges to S∞ = g₁ / (1 − r). Solid algebraic factoring and discriminant Δ = b² − 4ac fluency supports finding sequence indices and solving real-world depreciation or compound problems."),
                formulas = TextbookBookRepository.unitFormulas(
                    "mathematics_g12",
                    1,
                    listOf(
                        "Arithmetic Series: aₙ = a₁ + (n−1)d   •   Sₙ = (n/2)[2a₁ + (n−1)d]",
                        "Geometric Series: gₙ = g₁ rⁿ⁻¹   •   S∞ = g₁ / (1 − r)  (|r| < 1)",
                        "Algebraic Quadratic Formula: x = (−b ± √(b² − 4ac)) / (2a)",
                    ),
                ),
                workedExamples = listOf(
                    "Find S∞ of 12 + 4 + 4/3 + ...: a₁ = 12, r = 1/3 (|r| < 1), so S∞ = 12 / (1 − 1/3) = 18.",
                    "Solve 2x² − 5x + 2 = 0: Δ = 9 ⇒ x = 2 or x = 0.5.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "m_ex1",
                        question = "What is the sum of the infinite geometric series 9 + 3 + 1 + 1/3 + ... ?",
                        options = listOf("12", "13.5", "15", "Diverges"),
                        correctOptionIndex = 1,
                        answerExplanation = "First term a₁ = 9 and ratio r = 1/3 (< 1), so S∞ = 9 / (1 − 1/3) = 9 / (2/3) = 27/2 = 13.5.",
                    ),
                ),
            ),
            CourseLesson(
                id = "m_l2",
                number = 2,
                unitTitle = "Unit 2 • Limits & Continuity",
                title = "Limits, Asymptotes, Continuity & Geometry Bridges",
                subtitle = "One-Sided Limits, lim(sin x / x) = 1, Continuity & Tangent Slopes",
                objectives = listOf(
                    "Evaluate algebraic limits by factoring, rationalizing conjugates, and L'Hôpital-style algebraic cancellation",
                    "Use standard limits lim(x→0) (sin x)/x = 1 and lim(n→∞) (1 + 1/n)ⁿ = e",
                    "Test the three conditions for continuity of f(x) at x = c and locate asymptotes",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "lim f(x) = f(c)",
                lessonText = TextbookBookRepository.unitFullText("mathematics_g12", 2, "The limit lim(x→c) f(x) = L describes the value f(x) approaches as x approaches c from both left and right (independent of f(c)). Indeterminate 0/0 forms resolve by factoring polynomials or multiplying surds by conjugates, while ∞/∞ rational limits compare leading powers. Key trigonometric and exponential limits include lim(x→0) sin(x)/x = 1 and lim(x→∞) (1 + k/x)ˣ = eᵏ. A function is continuous at x = c iff f(c) is defined, the two-sided limit exists, and lim(x→c) f(x) = f(c). Geometric secant slopes converge in the limit to exact tangent slopes."),
                formulas = TextbookBookRepository.unitFormulas(
                    "mathematics_g12",
                    2,
                    listOf(
                        "Continuity at c: (1) f(c) defined  (2) lim(x→c⁻)f = lim(x→c⁺)f  (3) Limit = f(c)",
                        "Fundamental Limits: lim(x→0) sin(kx)/x = k   •   lim(x→∞) (1 + 1/x)ˣ = e",
                        "Pythagorean / Distance Geometry: c² = a² + b²   •   Slope = Δy / Δx",
                    ),
                ),
                workedExamples = listOf(
                    "Evaluate lim(x→3) (x² − 9)/(x − 3) = lim(x→3) (x + 3) = 6.",
                    "Evaluate lim(x→0) sin(5x)/(2x) = (5/2) · lim(x→0) sin(5x)/(5x) = 5/2.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "m_ex2",
                        question = "Evaluate lim(x → 0) [sin(4x) / x].",
                        options = listOf("0", "1/4", "1", "4"),
                        correctOptionIndex = 3,
                        answerExplanation = "Rewrite as 4 · [sin(4x) / (4x)]; as x → 0, sin(4x)/(4x) → 1, giving 4.",
                    ),
                ),
            ),
            CourseLesson(
                id = "m_l3",
                number = 3,
                unitTitle = "Unit 3 • Differential Calculus",
                title = "Derivatives, Product/Quotient & Chain Rules",
                subtitle = "f'(x) Definition, Polynomial, Exponential, Log & Trig Derivatives",
                objectives = listOf(
                    "Interpret derivative f'(x) as instantaneous rate of change and tangent line slope",
                    "Differentiate products, quotients, composite functions (Chain Rule), and implicit curves",
                    "Recall derivatives of eˣ, ln x, sin x, cos x, and tan x accurately",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "f'(x) = dy/dx",
                lessonText = TextbookBookRepository.unitFullText("mathematics_g12", 3, "The derivative f'(x) = lim(h→0) [f(x+h) − f(x)]/h measures instantaneous rate of change and tangent slope at every point of a smooth function. Core differentiation rules: Power Rule d/dx(xⁿ) = n xⁿ⁻¹; Product Rule (fg)' = f'g + fg'; Quotient Rule (f/g)' = (f'g − fg')/g²; Chain Rule d/dx[f(g(x))] = f'(g(x))·g'(x). Exponential and logarithmic derivatives follow d/dx(eˣ) = eˣ and d/dx(ln x) = 1/x."),
                formulas = TextbookBookRepository.unitFormulas(
                    "mathematics_g12",
                    3,
                    listOf(
                        "Power: (xⁿ)' = n xⁿ⁻¹   •   Product: (fg)' = f'g + fg'   •   Quotient: (f/g)' = (f'g − fg')/g²",
                        "Chain Rule: d/dx[f(g(x))] = f'(g(x)) · g'(x)",
                        "Transcendental: (eˣ)' = eˣ   •   (ln x)' = 1/x   •   (sin x)' = cos x   •   (cos x)' = −sin x",
                    ),
                ),
                workedExamples = listOf(
                    "Differentiate y = (3x² + 1)⁴ using Chain Rule: dy/dx = 4(3x² + 1)³ · (6x) = 24x(3x² + 1)³.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "m_ex3",
                        question = "What is the derivative f'(x) of f(x) = x³ · eˣ?",
                        options = listOf("3x² eˣ", "x² eˣ (3 + x)", "x³ + 3x²", "3x eˣ"),
                        correctOptionIndex = 1,
                        answerExplanation = "By Product Rule: (x³)'eˣ + x³(eˣ)' = 3x²eˣ + x³eˣ = x²eˣ(3 + x).",
                    ),
                ),
            ),
            CourseLesson(
                id = "m_l4",
                number = 4,
                unitTitle = "Unit 4 • Applications of Derivatives",
                title = "Extrema, Concavity, Related Rates, Optimization & Trig Identities",
                subtitle = "1st/2nd Derivative Tests, Inflection Points & Trigonometric Calculus",
                objectives = listOf(
                    "Locate critical points (f'(c) = 0 or undefined) and classify local maxima/minima",
                    "Determine concavity and inflection points from f''(x) and trigonometric derivatives",
                    "Solve real-world related rates and geometric area/volume optimization problems",
                ),
                durationMinutes = 55,
                isCompleted = false,
                isLocked = false,
                equationBadge = "f'(c) = 0",
                lessonText = TextbookBookRepository.unitFullText("mathematics_g12", 4, "Derivatives reveal curve geometry: f'(x) > 0 shows increasing intervals, f'(x) < 0 decreasing intervals, and critical points f'(c) = 0 mark candidate extrema. By the Second Derivative Test, if f'(c) = 0 and f''(c) < 0, c is a local maximum (concave down); if f''(c) > 0, c is a local minimum (concave up). Inflection points occur where concavity flips sign. Optimization maximizes profit/volume or minimizes cost/surface area subject to constraints, reinforced by Pythagorean trigonometry identities sin²θ + cos²θ = 1 and sin 2θ = 2 sinθ cosθ."),
                formulas = TextbookBookRepository.unitFormulas(
                    "mathematics_g12",
                    4,
                    listOf(
                        "2nd Derivative Test: f'(c) = 0 & f''(c) < 0 ⇒ Local Max;  f''(c) > 0 ⇒ Local Min",
                        "Trig Identities: sin²θ + cos²θ = 1   •   tan θ = sin θ / cos θ   •   sin 2θ = 2 sinθ cosθ",
                        "Mean Value Theorem: f'(c) = (f(b) − f(a)) / (b − a)",
                    ),
                ),
                workedExamples = listOf(
                    "Maximize area A = x(20 − x) of a rectangle with perimeter 40 m: A' = 20 − 2x = 0 ⇒ x = 10 m (a 10 m × 10 m square, A_max = 100 m²).",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "m_ex4",
                        question = "For f(x) = x³ − 3x² + 5, at which x-value does the function attain a local minimum?",
                        options = listOf("x = 0", "x = 1", "x = 2", "x = 3"),
                        correctOptionIndex = 2,
                        answerExplanation = "f'(x) = 3x² − 6x = 3x(x−2) = 0 gives x = 0, 2. f''(x) = 6x − 6; f''(2) = +6 > 0 confirms local minimum at x = 2.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12m_u5",
                number = 5,
                unitTitle = "Unit 5 • Integral Calculus",
                title = "Antiderivatives, Substitution & Definite Area/Volume",
                subtitle = "Fundamental Theorem of Calculus, Integration by Parts & Area Between Curves",
                objectives = listOf(
                    "Compute indefinite integrals using power, exponential, trig, and u-substitution rules",
                    "Evaluate definite integrals ∫ₐᵇ f(x)dx = F(b) − F(a) via the Fundamental Theorem",
                    "Calculate exact area between two curves and solids of revolution π∫[f(x)]² dx",
                ),
                durationMinutes = 55,
                isCompleted = false,
                isLocked = false,
                equationBadge = "∫ₐᵇ f(x)dx",
                lessonText = TextbookBookRepository.unitFullText("mathematics_g12", 5, "Integration reverses differentiation: ∫ xⁿ dx = xⁿ⁺¹/(n+1) + C (for n ≠ −1) and ∫ (1/x) dx = ln|x| + C. The Fundamental Theorem of Calculus links antiderivatives F(x) directly to definite signed area: ∫ₐᵇ f(x) dx = F(b) − F(a). Techniques include u-substitution for composite integrands and integration by parts ∫ u dv = u v − ∫ v du. Geometrically, total area enclosed between upper curve f(x) and lower curve g(x) on [a, b] equals ∫ₐᵇ (f(x) − g(x)) dx."),
                formulas = TextbookBookRepository.unitFormulas(
                    "mathematics_g12",
                    5,
                    listOf(
                        "Power Integral: ∫ xⁿ dx = xⁿ⁺¹/(n+1) + C (n ≠ −1)   •   ∫ 1/x dx = ln|x| + C",
                        "Fundamental Theorem: ∫ₐᵇ f(x) dx = F(b) − F(a)",
                        "Parts: ∫ u dv = u v − ∫ v du   •   Disk Volume: V = π ∫ₐᵇ [f(x)]² dx",
                    ),
                ),
                workedExamples = listOf(
                    "Evaluate ∫₀² (3x² + 2) dx = [x³ + 2x]₀² = (8 + 4) − 0 = 12.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12m_ex5",
                        question = "Evaluate the definite integral ∫₁³ 2x dx.",
                        options = listOf("4", "6", "8", "10"),
                        correctOptionIndex = 2,
                        answerExplanation = "Antiderivative is x²; [x²]₁³ = 3² − 1² = 9 − 1 = 8.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12m_u6",
                number = 6,
                unitTitle = "Unit 6 • 3D Geometry & Vectors",
                title = "Vectors in Space (R³), Dot/Cross Products, Lines & Planes",
                subtitle = "Distance in R³, Direction Cosines, Cross Area & Plane Equations",
                objectives = listOf(
                    "Compute 3D distances, midpoints, and vector magnitudes in R³",
                    "Use dot and cross products to find angles between vectors and parallelogram areas",
                    "Write vector, parametric, and scalar equations of lines and planes in space",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "ax+by+cz = d",
                lessonText = TextbookBookRepository.unitFullText("mathematics_g12", 6, "In three-dimensional space R³, distance between P(x₁,y₁,z₁) and Q(x₂,y₂,z₂) equals √[(x₂−x₁)² + (y₂−y₁)² + (z₂−z₁)²]. A line passing through r₀ parallel to direction vector v obeys r(t) = r₀ + t v. A plane passing through P₀(x₀,y₀,z₀) perpendicular to normal vector n = (a, b, c) satisfies n · (r − r₀) = 0, i.e., a(x − x₀) + b(y − y₀) + c(z − z₀) = 0. Cross product magnitude |u × v| gives the area of the parallelogram spanned by u and v."),
                formulas = TextbookBookRepository.unitFormulas(
                    "mathematics_g12",
                    6,
                    listOf(
                        "3D Distance: d = √(Δx² + Δy² + Δz²)   •   Dot Angle: cos θ = (u · v) / (|u||v|)",
                        "3D Line: r(t) = r₀ + t v   •   Plane: a(x − x₀) + b(y − y₀) + c(z − z₀) = 0",
                        "Parallelogram Area = |u × v|   •   Triangle Area = ½ |u × v|",
                    ),
                ),
                workedExamples = listOf(
                    "Plane through (1, 2, 0) with normal n = (2, −1, 3): 2(x−1) − 1(y−2) + 3z = 0 ⇒ 2x − y + 3z = 0.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12m_ex6",
                        question = "Which vector is normal (perpendicular) to the plane 3x − 4y + 5z = 12?",
                        options = listOf("(3, −4, 5)", "(3, 4, 12)", "(−4, 5, 12)", "(1, 1, 1)"),
                        correctOptionIndex = 0,
                        answerExplanation = "In plane equation ax + by + cz = d, coefficients (a, b, c) form normal vector n = (3, −4, 5).",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12m_u7",
                number = 7,
                unitTitle = "Unit 7 • Mathematical Proofs",
                title = "Direct Proofs, Contrapositive, Contradiction & Induction",
                subtitle = "Formal Logic, Counterexamples & Principle of Mathematical Induction",
                objectives = listOf(
                    "Construct truth tables for conditional (p ⇒ q), converse, inverse, and contrapositive",
                    "Prove algebraic and parity theorems using direct proof, contrapositive, and contradiction",
                    "Prove integer formulas P(n) for all n ≥ 1 via Base Case and Inductive Step",
                ),
                durationMinutes = 40,
                isCompleted = false,
                isLocked = false,
                equationBadge = "P(k) ⇒ P(k+1)",
                lessonText = TextbookBookRepository.unitFullText("mathematics_g12", 7, "Mathematical proofs establish universal truth beyond finite examples. A single counterexample suffices to disprove a universal statement ∀x P(x). Conditional implication p ⇒ q is logically equivalent to its contrapositive ¬q ⇒ ¬p. Proof by contradiction assumes p ∧ ¬q and derives an impossibility (such as proving √2 is irrational). Mathematical Induction proves statements for all integers n ≥ n₀ in two steps: (1) verify Base Case P(n₀), and (2) assume P(k) holds (Inductive Hypothesis) and deduce P(k+1)."),
                formulas = TextbookBookRepository.unitFormulas(
                    "mathematics_g12",
                    7,
                    listOf(
                        "Equivalence: (p ⇒ q) ≡ (¬q ⇒ ¬p) (Contrapositive)",
                        "Induction: (1) Verify P(1)   (2) Assume P(k) → Prove P(k+1)",
                        "Classic Sum: 1 + 2 + ... + n = n(n + 1)/2",
                    ),
                ),
                workedExamples = listOf(
                    "To prove 'if n² is odd then n is odd' by contrapositive: assume n is even (n = 2k) ⇒ n² = 4k² = 2(2k²), which is even.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12m_ex7",
                        question = "Which statement is ALWAYS logically equivalent to the conditional proposition 'If it rains, the ground is wet' (p ⇒ q)?",
                        options = listOf(
                            "If the ground is NOT wet, then it did NOT rain (¬q ⇒ ¬p)",
                            "If the ground is wet, then it rained (q ⇒ p)",
                            "If it does not rain, the ground is not wet (¬p ⇒ ¬q)",
                            "It rains and the ground is not wet",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "An implication p ⇒ q is logically equivalent only to its contrapositive ¬q ⇒ ¬p.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12m_u8",
                number = 8,
                unitTitle = "Unit 8 • Statistics",
                title = "Measures of Dispersion, Variance, Correlation & Sampling",
                subtitle = "Standard Deviation, Grouped Data, Normal Curve & Sampling Design",
                objectives = listOf(
                    "Compute mean, median, variance σ², and standard deviation σ for raw and grouped data",
                    "Compare variation across datasets using Coefficient of Variation (CV = σ/μ × 100%)",
                    "Interpret Z-scores, skewness, and Pearson correlation direction",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "σ = √Var(X)",
                lessonText = TextbookBookRepository.unitFullText("mathematics_g12", 8, "Beyond central tendency (mean, median, mode), Statistics quantifies spread using Range, Interquartile Range (Q₃ − Q₁), Variance σ² = Σ(xᵢ − μ)²/N (sample variance s² divides by n − 1), and Standard Deviation σ. Coefficient of Variation CV = (σ / μ) × 100% compares relative consistency between datasets with different units or means. Standardizing values via z = (x − μ)/σ places observations on the Normal Bell Curve (68–95–99.7% rule within ±1, ±2, ±3 standard deviations)."),
                formulas = TextbookBookRepository.unitFormulas(
                    "mathematics_g12",
                    8,
                    listOf(
                        "Population Variance: σ² = Σfᵢ(xᵢ − μ)² / N   •   Sample s² = Σ(xᵢ − x̄)² / (n − 1)",
                        "Coefficient of Variation: CV = (σ / μ) × 100%   •   Z-score: z = (x − μ)/σ",
                    ),
                ),
                workedExamples = listOf(
                    "For {4, 6, 8, 10, 12}: mean μ = 8, squared deviations = 16 + 4 + 0 + 4 + 16 = 40, σ² = 40/5 = 8, σ = √8 ≈ 2.83.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12m_ex8",
                        question = "If every score in a class exam is increased by adding +5 bonus points, what happens to the standard deviation σ?",
                        options = listOf("Remains unchanged", "Increases by 5", "Multiplies by 5", "Becomes zero"),
                        correctOptionIndex = 0,
                        answerExplanation = "Adding a constant shifts the mean by +5 while leaving all distances from the mean (dispersion/standard deviation) unchanged.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12m_u9",
                number = 9,
                unitTitle = "Unit 9 • Business & Optimization Math",
                title = "Compound Interest, Annuities, Amortization & Linear Programming",
                subtitle = "Time Value of Money, Sinking Funds & Corner-Point Optimization",
                objectives = listOf(
                    "Solve compound interest A = P(1 + r/k)^(kt) and continuous compounding A = P eʳᵗ",
                    "Compute future/present values of ordinary annuities and amortized loan payments",
                    "Maximize linear objectives P = ax + by at feasible region corner vertices",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "A = P(1+r/k)ᵏᵗ",
                lessonText = TextbookBookRepository.unitFullText("mathematics_g12", 9, "Financial mathematics models growth through compound interest A = P(1 + r/k)^(kt) and continuous compounding A = P eʳᵗ. Ordinary annuities pay equal periodic cashflows R over n periods: future value FV = R[(1+i)ⁿ − 1]/i and present value PV = R[1 − (1+i)⁻ⁿ]/i (used in mortgage/loan amortization). Linear Programming models resource allocation by maximizing or minimizing objective Z = c₁x + c₂y over linear inequality constraints—whose optimum always occurs at a vertex (corner point) of the feasible region."),
                formulas = TextbookBookRepository.unitFormulas(
                    "mathematics_g12",
                    9,
                    listOf(
                        "Compound Interest: A = P(1 + r/k)^(kt)   •   Continuous: A = P e^(rt)",
                        "Annuity FV: FV = R · [(1+i)ⁿ − 1] / i   •   PV: PV = R · [1 − (1+i)⁻ⁿ] / i",
                        "Linear Programming: Optimum Z = c₁x + c₂y occurs at feasible vertices",
                    ),
                ),
                workedExamples = listOf(
                    "Investing 10,000 ETB at 10% compounded annually for 2 years returns A = 10000(1.1)² = 12,100 ETB.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12m_ex9",
                        question = "Where does the maximum or minimum of a linear objective Z = 4x + 5y occur on a bounded feasible polygon?",
                        options = listOf(
                            "At a corner point (vertex) of the feasible region",
                            "At the geometric center of the polygon",
                            "Outside the first quadrant",
                            "Only where x = y",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "By the Fundamental Theorem of Linear Programming (Corner-Point Theorem), optima occur at vertices.",
                    ),
                ),
            ),
        ),
        notes = TextbookBookRepository.buildVerbatimUnitNotes(
            slug = "mathematics_g12",
            coursePrefix = "g12math",
            chapterLabelPrefix = "Grade 12 Mathematics",
            unitTitles = listOf(
                "Sequences and Series",
                "Introduction to Limits and Continuity",
                "Introduction to Differential Calculus",
                "Applications of Differential Calculus",
                "Introduction to Integral Calculus",
                "Three-Dimensional Geometry and Vectors in Space",
                "Mathematical Proofs",
                "Further on Statistics",
                "Mathematical Applications for Business and Consumers",
            ),
        ) + listOf(
            NoteArticle(
                id = "note_m1",
                title = "Units 1–4: Series, Limits, Derivatives & Optimization",
                chapter = "Grade 12 Math • Units 1–4",
                readTimeMinutes = 11,
                definition = "Master convergence of series, indeterminate limits, product/quotient/chain differentiation, and second-derivative curve sketching.",
                formula = "S∞ = a₁/(1−r) | lim sin(x)/x = 1 | (f/g)' = (f'g − fg')/g² | f'(c) = 0",
                explanation = """
### Unit 1: Series & Quadratics
• Infinite GP converges ONLY when −1 < r < 1.
• Discriminant Δ = b² − 4ac decides real vs. complex quadratic roots.

### Units 2–4: Calculus Differential Toolkit
• Differentiability at x = c implies continuity at x = c, but continuity does NOT guarantee differentiability (sharp corners like |x| at 0 fail!).
• Critical numbers satisfy f'(c) = 0 OR f'(c) undefined inside domain.
[FORMULA] Increasing: f'(x) > 0 | Concave Up: f''(x) > 0 | Inflection: f'' switches sign.
                """.trimIndent(),
                example = "Solve 2x² − 5x + 2 = 0: Δ = 9, roots x = 2 and x = 0.5.",
                keyTakeaways = listOf(
                    "Check endpoints as well as interior critical points for absolute extrema on closed intervals [a, b].",
                    "Always differentiate inner composite functions when applying Chain Rule.",
                ),
                isBookmarked = false,
                isRead = false,
            ),
            NoteArticle(
                id = "note_m2",
                title = "Units 5–9: Integrals, 3D Vectors, Proofs, Stats & Finance",
                chapter = "Grade 12 Math • Units 5–9",
                readTimeMinutes = 11,
                definition = "Definite integration for area/volume, 3D lines and planes, proof by induction, variance/Z-scores, and compound financial series complete Grade 12 Math.",
                formula = "∫ₐᵇ f(x)dx = F(b)−F(a) | a(x−x₀)+b(y−y₀)+c(z−z₀) = 0 | A = P(1+r/k)ᵏᵗ",
                explanation = """
### Unit 5: Integration Rules & Area
• Never forget '+ C' on indefinite integrals; definite integrals cancel '+ C'.
• Total enclosed area splits wherever f(x) and g(x) cross so integrand stays non-negative.

### Units 6–7: 3D Geometry & Proofs
• Two vectors u, v are orthogonal iff u · v = 0; parallel iff u × v = 0.
• Contrapositive (¬q ⇒ ¬p) shares exact truth table with (p ⇒ q).

### Units 8–9: Statistics & Business Math
[EXAM ALERT] Shifting every observation by +c keeps σ unchanged, while multiplying every observation by k scales σ by |k|!
                """.trimIndent(),
                example = "Area between y = x and y = x² on [0, 1] is ∫₀¹ (x − x²) dx = [x²/2 − x³/3]₀¹ = 1/6.",
                keyTakeaways = listOf(
                    "Normal vector coefficients (a, b, c) define the plane ax + by + cz = d.",
                    "Continuous compounding A = Peʳᵗ is the limit of (1 + r/k)ᵏᵗ as k → ∞.",
                ),
            ),
        ) + ExtremeSeriesNotesNatural.mathNotes.map { it.copy(isBookmarked = false, isRead = false) },
        flashcards = listOf(
            FlashcardItem("fc_m1", "Unit 1 • Sequences", "When does an infinite geometric series converge, and to what sum?", "It converges when |r| < 1, with sum S∞ = a₁ / (1 − r)."),
            FlashcardItem("fc_m2", "Unit 2 • Limits", "State the three conditions for f(x) to be continuous at x = c.", "(1) f(c) is defined, (2) lim(x→c) f(x) exists, and (3) lim(x→c) f(x) = f(c)."),
            FlashcardItem("fc_m3", "Unit 3 • Derivatives", "Write the Quotient Rule for d/dx [f(x) / g(x)].", "(f'g − f g') / g²."),
            FlashcardItem("fc_m4", "Unit 5 • Integration", "State the Fundamental Theorem of Calculus for ∫ₐᵇ f(x) dx.", "F(b) − F(a), where F'(x) = f(x)."),
            FlashcardItem("fc_m5", "Unit 6 • 3D Space", "How do you test whether two 3D planes are perpendicular?", "Their normal vectors satisfy n₁ · n₂ = 0."),
            FlashcardItem("fc_m6", "Unit 7 • Proofs", "What are the two mandatory steps of Mathematical Induction?", "(1) Prove Base Case P(n₀), and (2) Assume P(k) and prove P(k + 1)."),
        ),
        videos = listOf(
            VideoLesson("vid_m1", 1, "Units 1–4: Limits, Derivatives & Curve Sketching", "Walkthrough of indeterminate limits, chain rule, and extrema tests.", "16:20", "IlNAJl36-10", 0.0f, false),
            VideoLesson("vid_m2", 2, "Units 5–9: Integration Areas, 3D Planes & Financial Series", "Step-by-step ESSLCE drills on u-substitution, 3D vectors, and compound annuities.", "18:45", "smart_g12m_2", 0.0f, false),
        ),
    )

    fun createSocialScienceCourse(): Course = Course(
        id = "course_g12_soc_math",
        title = "Mathematics",
        subject = "Mathematics",
        levelBadge = "Grade 12 • Social Sci",
        grade = GradeLevel.GRADE_12,
        description = "Complete Grade 12 Social Science Mathematics course built from all 9 curriculum units: Sequences & Series, Limits & Derivatives, Integrals, Linear Programming, Probability/Statistics, and Business & Consumer Finance.",
        instructor = "Dr. Selamawit Tadesse",
        durationText = "14h 10m",
        totalLessonsLabel = "9 Units • 36 Lessons",
        rating = 4.9,
        progressPercent = 0,
        isEnrolled = true,
        isFavorite = false,
        isDownloaded = true,
        theme = SubjectTheme.MATH,
        stream = AcademicStream.SOCIAL_SCIENCE,
        curriculumOrder = 1,
        coverTag = "9 Units • max P & Annuity",
        overviewSummary = "Tailored for Grade 12 Social Science across all 9 Mathematics curriculum units plus Extreme Series Social Science summaries: Sequences & Series, Limits & Continuity, Differential & Marginal Analysis, Integral Basics, 3D Geometry/Proofs, Statistics, Linear Programming, and Business/Consumer Math.",
        lessons = listOf(
            CourseLesson(
                id = "g12sm_u1",
                number = 1,
                unitTitle = "Unit 1 • Sequences & Series",
                title = "Arithmetic & Geometric Sequences and Sigma Notation",
                subtitle = "1.1–1.5 Growth Modeling, Finite Sums & Infinite Convergent Series",
                objectives = listOf("Distinguish arithmetic and geometric growth rules", "Calculate finite and infinite convergent series sums"),
                durationMinutes = 40,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Sₙ = Σ aₖ",
                lessonText = TextbookBookRepository.unitFullText("mathematics_g12", 1, "Arithmetic sequences add a constant difference d per period (simple salary increments or linear depreciation), whereas geometric sequences multiply by ratio r (population growth and compound interest). Whenever |r| < 1, infinite multiplier streams sum cleanly to S∞ = a₁ / (1 − r)."),
                formulas = TextbookBookRepository.unitFormulas("mathematics_g12", 1, listOf("AP: aₙ = a₁ + (n−1)d,  Sₙ = (n/2)(a₁ + aₙ)", "GP: gₙ = g₁rⁿ⁻¹,  S∞ = g₁/(1 − r)")),
                workedExamples = listOf("An economy multiplier where 75% of extra income re-circulates (r = 0.75) turns 100 ETB initial spending into 100/(1−0.75) = 400 ETB total impact."),
                exercises = listOf(
                    LessonExercise("g12sm_ex1", "Evaluate the sum of the first 10 terms of arithmetic sequence 3, 7, 11, ... (d = 4).", listOf("180", "210", "240", "420"), 1, "a₁₀ = 3 + 9(4) = 39; S₁₀ = (10/2)(3 + 39) = 5 × 42 = 210."),
                ),
            ),
            CourseLesson(
                id = "g12sm_u2",
                number = 2,
                unitTitle = "Unit 2 • Limits & Continuity",
                title = "Limits, Economic Thresholds & Continuous Functions",
                subtitle = "2.1–2.4 Graphical Limits, Rational Factoring & Continuity Criteria",
                objectives = listOf("Evaluate polynomial and rational limits cleanly", "Check left-hand and right-hand continuity at boundary points"),
                durationMinutes = 40,
                isCompleted = false,
                isLocked = false,
                equationBadge = "lim f(x)",
                lessonText = TextbookBookRepository.unitFullText("mathematics_g12", 2, "Limits describe long-run economic trends as time or output scales toward targets or infinity, while continuity ensures cost and revenue models behave smoothly without sudden jumps unless tax brackets change piecewise."),
                formulas = TextbookBookRepository.unitFormulas("mathematics_g12", 2, listOf("lim(x→c) f(x) = f(c) for continuity", "lim(x→∞) 1/xᵖ = 0 (p > 0)")),
                workedExamples = listOf("Average production cost AC(x) = (500 + 20x)/x approaches marginal unit cost 20 ETB as x → ∞."),
                exercises = listOf(
                    LessonExercise("g12sm_ex2", "Evaluate lim(x → 2) (x² − 4)/(x − 2).", listOf("0", "2", "4", "Undefined"), 2, "Factor numerator (x−2)(x+2)/(x−2) = x+2 → 2+2 = 4."),
                ),
            ),
            CourseLesson(
                id = "g12sm_u3",
                number = 3,
                unitTitle = "Unit 3 • Differential Calculus",
                title = "Derivatives & Marginal Cost, Revenue and Profit",
                subtitle = "3.1–3.4 Power/Product/Chain Rules & Economic Marginals",
                objectives = listOf("Differentiate polynomial, exponential, and logarithmic business models", "Compute Marginal Cost C'(x), Marginal Revenue R'(x), and Profit P'(x)"),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "MR = R'(x)",
                lessonText = TextbookBookRepository.unitFullText("mathematics_g12", 3, "In Social Science and Business, the derivative C'(x) gives Marginal Cost (cost of producing one additional unit), R'(x) gives Marginal Revenue, and P'(x) = R'(x) − C'(x) measures Marginal Profit."),
                formulas = TextbookBookRepository.unitFormulas("mathematics_g12", 3, listOf("Marginal Cost: MC = C'(x)   •   Marginal Revenue: MR = R'(x)", "(xⁿ)' = n xⁿ⁻¹   •   (eᵏˣ)' = k eᵏˣ")),
                workedExamples = listOf("If C(x) = 1000 + 8x + 0.05x², Marginal Cost at x = 40 units is C'(40) = 8 + 0.1(40) = 12 ETB/unit."),
                exercises = listOf(
                    LessonExercise("g12sm_ex3", "If total revenue is R(x) = 60x − 0.5x², what is Marginal Revenue at x = 20?", listOf("20", "40", "50", "100"), 1, "R'(x) = 60 − x; at x = 20, MR = 60 − 20 = 40."),
                ),
            ),
            CourseLesson(
                id = "g12sm_u4",
                number = 4,
                unitTitle = "Unit 4 • Applications of Derivatives",
                title = "Maximum Profit, Minimum Average Cost & Elasticity",
                subtitle = "4.1–4.4 First/Second Derivative Optimization for Markets",
                objectives = listOf("Locate profit-maximizing production where MR = MC", "Verify maxima/minima using the Second Derivative Test"),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "MR = MC",
                lessonText = TextbookBookRepository.unitFullText("mathematics_g12", 4, "A firm maximizes profit P(x) = R(x) − C(x) at the production level where P'(x) = 0 (i.e., Marginal Revenue equals Marginal Cost: MR = MC) and P''(x) < 0."),
                formulas = TextbookBookRepository.unitFormulas("mathematics_g12", 4, listOf("Profit Peak: R'(x) = C'(x) with P''(x) < 0", "Elasticity of Demand: E = (p/q) · (dq/dp)")),
                workedExamples = listOf("Given R(x) = 100x and C(x) = 200 + 20x + x², MR = 100 = MC = 20 + 2x ⇒ optimal output x = 40 units."),
                exercises = listOf(
                    LessonExercise("g12sm_ex4", "At what condition does a smooth profit function P(x) = R(x) − C(x) achieve an interior maximum?", listOf("R'(x) = C'(x) and P''(x) < 0", "R(x) = 0", "C'(x) = 0 only", "P''(x) > 0"), 0, "Setting P'(x) = 0 gives MR = MC, and P''(x) < 0 guarantees concave-down maximum."),
                ),
            ),
            CourseLesson(
                id = "g12sm_u5",
                number = 5,
                unitTitle = "Unit 5 • Integral Calculus",
                title = "Antiderivatives, Total Cost Recovery & Gini/Surplus Area",
                subtitle = "5.1–5.3 Indefinite Integrals & Recovering Totals from Marginal Rates",
                objectives = listOf("Recover C(x) = ∫ MC dx + Fixed Cost", "Compute definite area and consumer/producer surplus"),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "C(x) = ∫MC dx",
                lessonText = TextbookBookRepository.unitFullText("mathematics_g12", 5, "Integrating Marginal Cost recovers Total Cost C(x) with fixed cost C(0) determining integration constant C. Definite integrals measure cumulative investment, Lorenz curve income inequality (Gini index), and consumer surplus."),
                formulas = TextbookBookRepository.unitFormulas("mathematics_g12", 5, listOf("∫ xⁿ dx = xⁿ⁺¹/(n+1) + C   •   Total Change = ∫ₐᵇ f'(x) dx = f(b) − f(a)")),
                workedExamples = listOf("If MC = 4x + 10 and fixed cost is 500 ETB, C(x) = 2x² + 10x + 500."),
                exercises = listOf(
                    LessonExercise("g12sm_ex5", "If Marginal Cost is C'(x) = 6x + 5 and Fixed Cost C(0) = 200, what is Total Cost C(x)?", listOf("3x² + 5x + 200", "6x² + 5x + 200", "3x² + 200", "6x + 205"), 0, "Integrate 6x + 5 → 3x² + 5x + K; using C(0) = 200 gives K = 200."),
                ),
            ),
            CourseLesson(
                id = "g12sm_u6",
                number = 6,
                unitTitle = "Unit 6 • 3D Vectors & Logic Proofs",
                title = "Spatial Vectors & Formal Deductive Arguments",
                subtitle = "Units 6–7 Condensed: Coordinate Space, Contrapositive & Induction",
                objectives = listOf("Compute 3D distances and dot products", "Construct contrapositive and inductive proofs"),
                durationMinutes = 40,
                isCompleted = false,
                isLocked = false,
                equationBadge = "p⇒q ≡ ¬q⇒¬p",
                lessonText = TextbookBookRepository.unitFullText("mathematics_g12", 6, "Spatial geometry measures 3D distances √(Δx²+Δy²+Δz²) while formal logic tests policy and mathematical arguments via truth tables, contrapositive equivalence (p ⇒ q ≡ ¬q ⇒ ¬p), and induction."),
                formulas = TextbookBookRepository.unitFormulas("mathematics_g12", 6, listOf("3D Distance: √(Δx² + Δy² + Δz²)   •   Dot Product: u·v = |u||v|cosθ", "Induction: Base Case P(1) + Step P(k) ⇒ P(k+1)")),
                workedExamples = listOf("Checking budget allocation across 3 warehouses uses 3-component vector sums and dot products."),
                exercises = listOf(
                    LessonExercise("g12sm_ex6", "Which logical rule transforms 'If sales rise, profits rise' into its equivalent contrapositive?", listOf("If profits do NOT rise, sales did NOT rise", "If profits rise, sales rise", "Sales never rise", "If sales fall, profits rise"), 0, "Contrapositive negates and reverses both hypothesis and conclusion."),
                ),
            ),
            CourseLesson(
                id = "g12sm_u7",
                number = 7,
                unitTitle = "Unit 7 • Statistics & Sampling",
                title = "Measures of Spread, Index Numbers & Sampling Methods",
                subtitle = "Unit 8 Core: Grouped Variance, CV, Skewness & Survey Bias",
                objectives = listOf("Compute grouped mean, variance, standard deviation, and Coefficient of Variation", "Compare random, stratified, systematic, and cluster survey sampling"),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "CV = σ / μ",
                lessonText = TextbookBookRepository.unitFullText("mathematics_g12", 8, "Social scientists analyze economic and demographic surveys using standard deviation σ, Coefficient of Variation CV = (σ/μ)×100%, Z-scores, and unbiased sampling methods (simple random, stratified by region/grade, systematic k-th selection, and cluster sampling)."),
                formulas = TextbookBookRepository.unitFormulas("mathematics_g12", 8, listOf("σ = √[Σ(x − μ)² / N]   •   CV = (σ / μ) × 100%   •   z = (x − μ)/σ")),
                workedExamples = listOf("Comparing Market A (mean 100, σ = 10 → CV = 10%) vs Market B (mean 500, σ = 25 → CV = 5%) shows Market B has lower relative volatility."),
                exercises = listOf(
                    LessonExercise("g12sm_ex7", "Which sampling method divides a population into non-overlapping subgroups (like Grade levels) and samples proportionally from each?", listOf("Stratified random sampling", "Convenience sampling", "Snowball sampling", "Voluntary response"), 0, "Stratified sampling draws random subsamples from each distinct stratum."),
                ),
            ),
            CourseLesson(
                id = "g12sm_u8",
                number = 8,
                unitTitle = "Unit 8 • Linear Programming",
                title = "Linear Programming & Corner-Point Optimization",
                subtitle = "Unit 9 Part A: Resource Constraints, Feasible Regions & Simplex Logic",
                objectives = listOf("Graph systems of linear inequalities to shade feasible polygons", "Identify maximum profit or minimum cost at feasible vertices"),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "max P = ax + by",
                lessonText = TextbookBookRepository.unitFullText("mathematics_g12", 7, "Linear programming optimizes a linear objective function (maximizing crop/factory profit or minimizing transport cost) subject to linear constraints. By the Corner-Point Theorem, any bounded optimum always lies at a vertex of the feasible polygon."),
                formulas = TextbookBookRepository.unitFormulas("mathematics_g12", 7, listOf("Maximize Z = c₁x + c₂y   subject to   aᵢx + bᵢy ≤ Rᵢ,  x,y ≥ 0")),
                workedExamples = listOf("Testing vertices (0,0), (0,8), (6,5), and (9,0) for P = 4x + 5y gives P(6,5) = 24 + 25 = 49 (maximum)."),
                exercises = listOf(
                    LessonExercise("g12sm_ex8", "Where must the optimal value of a bounded linear programming problem occur?", listOf("At one or more corner points (vertices) of the feasible region", "Strictly at the center of the polygon", "Outside the constraint lines", "Along negative axes"), 0, "By the Corner-Point Theorem, linear optima occur at feasible vertices."),
                ),
            ),
            CourseLesson(
                id = "g12sm_u9",
                number = 9,
                unitTitle = "Unit 9 • Business & Consumer Math",
                title = "Compound Interest, Annuities, Taxes & Amortization",
                subtitle = "Unit 9 Part B: Purchasing Power, Savings Plans & Installment Loans",
                objectives = listOf("Calculate compound growth, present/future annuities, and effective annual yield", "Analyze VAT, income tax brackets, depreciation, and loan amortization schedules"),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "A = P(1+r/n)ⁿᵗ",
                lessonText = TextbookBookRepository.unitFullText("mathematics_g12", 9, "Practical Ethiopian business and consumer decisions depend on compound interest A = P(1 + r/n)ⁿᵗ, annuity future/present formulas for pension and mortgage savings, percentage markups/discounts, depreciation, and progressive tax brackets."),
                formulas = TextbookBookRepository.unitFormulas("mathematics_g12", 9, listOf("Compound: A = P(1 + r/n)ⁿᵗ   •   Effective Rate: r_eff = (1 + r/n)ⁿ − 1", "Annuity FV = R[(1+i)ᵐ − 1]/i   •   Amortization Payment R = P·i / [1 − (1+i)⁻ᵐ]")),
                workedExamples = listOf("10,000 ETB at 8% compounded annually for 3 years yields 10,000 × (1.08)³ ≈ 12,597 ETB."),
                exercises = listOf(
                    LessonExercise("g12sm_ex9", "If 20,000 ETB is invested at 10% simple vs. annual compound interest for 2 years, how much MORE does compound interest earn?", listOf("200 ETB", "400 ETB", "2,000 ETB", "4,200 ETB"), 0, "Simple interest = 20000×0.10×2 = 4,000 ETB. Compound interest = 20000(1.1² − 1) = 4,200 ETB. Difference = 200 ETB."),
                ),
            ),
        ),
        notes = TextbookBookRepository.buildVerbatimUnitNotes(
            slug = "mathematics_g12",
            coursePrefix = "g12socmath",
            chapterLabelPrefix = "Grade 12 Mathematics",
            unitTitles = listOf(
                "Sequences and Series",
                "Introduction to Limits and Continuity",
                "Introduction to Differential Calculus",
                "Applications of Differential Calculus",
                "Introduction to Integral Calculus",
                "Three-Dimensional Geometry and Vectors in Space",
                "Mathematical Proofs",
                "Further on Statistics",
                "Mathematical Applications for Business and Consumers",
            ),
        ) + listOf(
            NoteArticle(
                id = "note_g12sm_calc",
                title = "Social Science Calculus & Optimization Summary",
                chapter = "Grade 12 Social Math • Units 1–5 & 8",
                readTimeMinutes = 10,
                definition = "Marginal cost/revenue derivatives, integral cost recovery, and Linear Programming vertices give Social Science students complete quantitative decision tools.",
                formula = "MC = C'(x) | MR = R'(x) | Optimal Profit: MR = MC | Z_opt at Corners",
                explanation = """
### Economic Calculus Quick Reference
• Average Cost AC(x) = C(x)/x is minimized where Average Cost equals Marginal Cost (AC = MC).
• Definite integral ∫ₐᵇ MR(x) dx computes total change in revenue between outputs a and b.

### Linear Programming Steps
1. Define decision variables x, y ≥ 0.
2. Write constraint inequalities and graph boundary lines.
3. Find feasible intersection vertices and evaluate objective Z = c₁x + c₂y at every vertex.
                """.trimIndent(),
                example = "Profit Maximization: If R(x) = 80x − x² and C(x) = 100 + 20x, MR = 80 − 2x = MC = 20 ⇒ x = 30 units.",
                keyTakeaways = listOf(
                    "Always test ALL corner vertices—never assume a visual guess wins.",
                    "Coefficient of Variation (σ/μ) compares risk across different investment sizes fairly.",
                ),
                isBookmarked = false,
                isRead = false,
            ),
            NoteArticle(
                id = "note_g12sm_fin",
                title = "Statistics, Sampling & Business Consumer Finance",
                chapter = "Grade 12 Social Math • Units 7 & 9",
                readTimeMinutes = 9,
                definition = "Master stratified/cluster survey design, variance/CV dispersion, compound annuities, and installment loan amortization.",
                formula = "A = P(1+r/n)ⁿᵗ | FV = R[(1+i)ᵐ − 1]/i | CV = (σ/μ)×100%",
                explanation = """
### Business & Consumer Math Checklist
• Nominal rate compounded monthly divides annual rate by 12 (i = r/12) and multiplies years by 12 (m = 12t).
• Effective Annual Rate (EAR) rises above nominal APR whenever compounding frequency n > 1.
[EXAM ALERT] Read carefully whether a problem pays at the END of each period (Ordinary Annuity) or BEGINNING (Annuity Due = multiply ordinary factor by (1 + i))!
                """.trimIndent(),
                example = "12% annual interest compounded monthly equals i = 1% per month, giving effective annual rate (1.01)¹² − 1 ≈ 12.68%.",
                keyTakeaways = listOf(
                    "Compound interest earns interest on prior interest, outgrowing simple interest exponentially.",
                    "Stratified sampling reduces sampling error across distinct demographic groups.",
                ),
            ),
        ) + ExtremeSeriesNotesSocial.mathNotes.map { it.copy(isBookmarked = false, isRead = false) },
        flashcards = listOf(
            FlashcardItem("fc_g12sm_1", "Marginal Calculus", "What equality identifies interior maximum profit using derivatives?", "Marginal Revenue equals Marginal Cost (R'(x) = C'(x)) with P''(x) < 0."),
            FlashcardItem("fc_g12sm_2", "Linear Programming", "State the Corner-Point Theorem of Linear Programming.", "If an optimum exists on a bounded feasible region, it must occur at least at one vertex (corner point)."),
            FlashcardItem("fc_g12sm_3", "Business Math", "Give the formula for compound amount A after t years at rate r compounded n times/year.", "A = P(1 + r/n)^(nt)."),
            FlashcardItem("fc_g12sm_4", "Statistics", "Why use Coefficient of Variation (CV) instead of standard deviation alone?", "CV = σ/μ expresses relative percentage spread, enabling fair comparison across different means or currencies."),
        ),
        videos = listOf(
            VideoLesson("vid_g12sm_1", 1, "Marginal Cost/Revenue & Corner-Point Linear Programming", "Solved Social Science exam walkthroughs on MR = MC and feasible polygons.", "15:10", "smart_g12sm_1", 0.0f, false),
            VideoLesson("vid_g12sm_2", 2, "Compound Interest, Annuities & Dispersion Statistics", "Practical financial math and CV/variance drills for Grade 12 ESSLCE.", "16:30", "smart_g12sm_2", 0.0f, false),
        ),
    )
}
