package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

/**
 * Ethiopian Education Physics Entrance Exam — 2017 E.C.
 * Subject Code: 04 (Physics) | Booklet Code: 321 | Questions 31 – 60
 */
fun createPhysics2017QuestionsPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2017_phys_q31",
        prompt = "31. If two vectors a and b, with respective magnitudes of a and b, form an angle α between them when they are connected tail to tail, then the expression ab cos α defines the value of",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "scalar product of a and b.",
            "resultant of a and b.",
            "projection of a on b.",
            "vector product of a and b.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vector Dot Product",
        explanation = "The scalar product (also called the dot product) of two vectors a and b is defined as a · b = ab cos α, yielding a scalar quantity. (By comparison, the vector/cross product has magnitude ab sin α, and the scalar projection of a onto b is a cos α).",
    ),
    ExamQuestion(
        id = "ee2017_phys_q32",
        prompt = "32. Which one of the following statements is correct about the properties of waves (optical images)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Real images can be magnified but virtual images cannot.",
            "Virtual images can be magnified but real images cannot.",
            "Virtual images can be displayed on a screen unlike the real ones.",
            "Real images can be displayed on a screen unlike the virtual ones.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Geometric Optics",
        explanation = "A real image is formed when light rays actually converge at a physical location in space, which allows it to be captured and displayed on a screen. A virtual image is formed where light rays only appear to diverge from (such as behind a plane mirror or through a magnifying glass), so it cannot be projected onto a screen. Both real and virtual images can be magnified depending on the mirror or lens configuration.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q33",
        prompt = "33. An object moving in one dimension with constant acceleration a travels through a displacement s in a time interval t. If its velocity at the initial time t = 0 is vᵢ, and its velocity at a later time t is v_f, which of the following is a correct relation between the given quantities?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "s = ((v_f − vᵢ)/2)t",
            "s = vᵢt + ½at²",
            "s = (v_f² − vᵢ²)/a",
            "s = v_f·t − ½at²",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Kinematic Equations",
        explanation = "For one-dimensional motion with constant acceleration a, the standard kinematic equation relating displacement s, initial velocity vᵢ, acceleration a, and time t is:\ns = vᵢt + ½at².\nOption A requires addition (v_f + vᵢ)/2 rather than subtraction, Option C requires 2a in the denominator rather than a, and Option B is the fundamental primary kinematic equation in the curriculum.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q34",
        prompt = "34. If the critical angle for an optically denser medium to air boundary is 53°, what will be the refractive index of the medium? (Assume the index of refraction of air is 1.00, sin 53° = cos 37° = 0.8, cos 53° = sin 37° = 0.6)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "−1.25 (Booklet typo for 1.25)",
            "1.00",
            "1.33",
            "1.67",
        ),
        correctOptionIndex = 0, // A*
        marks = 1,
        topicTag = "Refraction & Critical Angle",
        explanation = "Using Snell's law for total internal reflection at the critical angle θ_c:\nn₁ sin(θ_c) = n₂ sin(90°).\nSubstituting n₂ = 1.00 and θ_c = 53° gives n₁ = 1 / sin(53°) = 1 / 0.8 = 1.25.\nNote: Refractive index is always positive (≥ 1); Option A contains a printing sign typo (−1.25) in the official exam booklet instead of 1.25.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q35",
        prompt = "35. Given the displacement vector A = (3î − 4ĵ) m, what is the unit vector in the direction of A?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "0.6î + 0.8ĵ",
            "0.8î − 0.6ĵ",
            "0.6î − 0.8ĵ",
            "−0.6î + 0.8ĵ",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Unit Vectors",
        explanation = "The unit vector û is obtained by dividing the vector by its magnitude:\n|A| = √(3² + (−4)²) = √(9 + 16) = √25 = 5 m.\nTherefore, û = (3î − 4ĵ) / 5 = 0.6î − 0.8ĵ.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q36",
        prompt = "36. Suppose that you are given two forces with F₁ = 75 N in the direction of 53° west of north and F₂ = 100 N in the direction of 37° east of north. If you add the two forces using analytical and graphical methods and represent using graphical scale of 1 cm for 10 N force, what are the possible length and direction of the arrow line for the resultant vector?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "1.73 cm to 45° North of East",
            "1.25 cm to the North",
            "17.3 cm to 45° North of East",
            "12.5 cm to the North",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Force Components",
        explanation = "Resolve both forces into East (+x) and North (+y) components:\n• F₁ (53° West of North): F₁x = −75 sin(53°) = −75(0.8) = −60 N; F₁y = 75 cos(53°) = 75(0.6) = 45 N.\n• F₂ (37° East of North): F₂x = 100 sin(37°) = 100(0.6) = +60 N; F₂y = 100 cos(37°) = 100(0.8) = 80 N.\nSumming components: Rx = −60 + 60 = 0 N (no East/West component), Ry = 45 + 80 = 125 N (due North).\nAt a scale of 1 cm = 10 N, the arrow length is 125 / 10 = 12.5 cm pointing North.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q37",
        prompt = "37. Suppose a particle of mass m is tied to a string and then whirled around in a horizontal circle of radius r about the center O as shown in the figure. If the string makes an angle of θ to the vertical while rotating, the component of the force that is responsible for the circular motion of the mass by providing the centripetal force is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "T sin θ",
            "T cos θ",
            "mg sin θ",
            "mg cos θ",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Circular Motion",
        diagramId = "q37_conical_pendulum",
        explanation = "In a conical pendulum, tension T acts along the string at an angle θ from the vertical. Its vertical component (T cos θ) balances the downward weight (mg), while its horizontal component (T sin θ) points radially inward toward the center O of the circular path, providing the required centripetal force.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q38",
        prompt = "38. Which one of the following statements is correct about the fundamental forces in nature and their applications?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The force that keeps the nucleus of an atom from flying apart due to the repulsive force between protons is the weak nuclear force.",
            "The gravitational force makes planets to revolve around the Sun and to follow their orbital path.",
            "The force that arises in most radioactive processes and in nuclear reactions that generate the Sun's energy is the strong nuclear force.",
            "The electromagnetic force is the force that keeps protons and neutrons bound together in the nucleus of an atom.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Fundamental Forces",
        explanation = "Gravity is the long-range attractive force governing planetary orbits around the Sun. By contrast, the strong nuclear force binds protons and neutrons together in the nucleus (making A and D false), and the weak nuclear force governs radioactive beta decay (making C false).",
    ),
    ExamQuestion(
        id = "ee2017_phys_q39",
        prompt = "39. A spring stores 120 J of elastic potential energy when it is stretched by 0.5 m. What is the potential energy stored by the spring when it is stretched by 1.5 m?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "480 J",
            "960 J",
            "1080 J",
            "540 J",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Elastic Potential Energy",
        explanation = "Elastic potential energy is U = ½kx², meaning U is proportional to x². Stretching the spring from 0.5 m to 1.5 m triples the extension (x₂ / x₁ = 1.5 / 0.5 = 3). Thus, the stored energy increases by a factor of 3² = 9:\nU₂ = 9 × 120 J = 1080 J.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q40",
        prompt = "40. The velocity-time graph of an object moving in a straight line is shown in the figure. What is the magnitude of the total displacement covered by the object in the time interval of 14 seconds?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "102 m",
            "90 m",
            "54 m",
            "42 m",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Velocity-Time Graphs",
        diagramId = "q40_vt_graph",
        explanation = "Displacement equals the net signed area under the velocity-time graph from t = 0 to t = 14 s:\n• From t = 0 to t = 2 s (triangle below axis): Area₁ = ½ × 2 × (−6) = −6 m.\n• From t = 2 to t = 14 s (trapezoid above axis with bottom base = 14 − 2 = 12 s, top base = 10 − 6 = 4 s, height = 12 m/s): Area₂ = ½ × (12 + 4) × 12 = 96 m.\nTotal displacement = −6 m + 96 m = 90 m.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q41",
        prompt = "41. A crane at port is used to lift 10,000 kg object to a height of 20 m. If the power developed by the crane is 50,000 W, how long does it take to lift the object? (Acceleration due to gravity, g = 10 m/s²)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "400 s",
            "40 s",
            "4 s",
            "2 s",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Work, Energy & Power",
        explanation = "Power is work divided by time: P = W / t = (mgh) / t.\nSolving for time: t = (mgh) / P = (10,000 kg × 10 m/s² × 20 m) / 50,000 W = 2,000,000 / 50,000 = 40 s.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q42",
        prompt = "42. A system of four masses m₁ = 4 kg, m₂ = 4 kg, m₃ = 5 kg and m₄ = 3 kg are located in the xy-plane at the coordinates of (0, 0), (30 cm, 0), (−40 cm, 0) and (0, 20 cm), respectively. What is the coordinate of the center of mass of the system?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "(20 cm, 3.75 cm)",
            "(−6.7 cm, 5 cm)",
            "(−5 cm, 10 cm)",
            "(−5 cm, 3.75 cm)",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Center of Mass",
        explanation = "Total mass M = 4 + 4 + 5 + 3 = 16 kg.\n• x_cm = [4(0) + 4(30) + 5(−40) + 3(0)] / 16 = (0 + 120 − 200 + 0) / 16 = −80 / 16 = −5 cm.\n• y_cm = [4(0) + 4(0) + 5(0) + 3(20)] / 16 = 60 / 16 = 3.75 cm.\nThus, the center of mass is at (−5 cm, 3.75 cm).",
    ),
    ExamQuestion(
        id = "ee2017_phys_q43",
        prompt = "43. Which of the following concepts of physics are the primary focus points in mechanical engineering?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Dynamics, Thermodynamics, Force, and Stress",
            "Geometric optics, Electrostatics, Thermodynamics, and Stress",
            "Molecular physics, Dynamics, Nuclear physics, and Force",
            "Nuclear physics, Geometric optics, Dynamics, and Force",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Physics & Engineering",
        explanation = "Mechanical engineering centers on the design, analysis, and manufacturing of mechanical and thermal systems, relying primarily on classical mechanics (forces, dynamics), strength of materials (stress and strain), and thermodynamics.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q44",
        prompt = "44. Which one of the following defense technologies is correctly matched with its working principle?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "A radar is a rocket propelled weapon designed to deliver an explosive weapon with a great accuracy at high speed.",
            "Missiles radiate electromagnetic signal and examine the echo received to identify the location of the target.",
            "Drones radiate electromagnetic signal and examine the echo received to identify the location of the target.",
            "Infrared device uses heat emission to identify objects that cannot be detected using available light sources.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Physics & Technology",
        explanation = "Infrared (thermal) imaging sensors detect infrared radiation (heat) naturally emitted by warm objects, allowing detection in darkness or smoke. Statements A, B, and C swap the definitions of radar (radio echo detection) and missiles (rocket-propelled weapons).",
    ),
    ExamQuestion(
        id = "ee2017_phys_q45",
        prompt = "45. Which one of the following phenomena occurs during change of phases of a matter? During a phase change from",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "solid to liquid, heat energy is released from a substance while its temperature remains constant.",
            "gas to liquid, heat energy is absorbed by a substance while its temperature remains constant.",
            "liquid to gas, heat energy is absorbed by a substance while its temperature remains constant.",
            "liquid to solid, heat energy is released from a substance while its temperature changes uniformly.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Phase Changes",
        explanation = "During boiling/vaporization (liquid to gas), a substance absorbs latent heat of vaporization to overcome intermolecular attractions without changing its kinetic energy, so its temperature stays constant until the phase change completes.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q46",
        prompt = "46. Assume that a ball is thrown horizontally from a building of height h above the ground with initial speed v₀. Which one of the following statements is correct about the motion of the object?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Its vertical component velocity remains constant.",
            "Its horizontal component acceleration is zero.",
            "Its horizontal component velocity uniformly increases.",
            "Its vertical component acceleration is zero.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Projectile Motion",
        explanation = "Neglecting air resistance, the only force acting on a projectile is gravity, which acts strictly vertically downward (a_y = −g). Because there is no horizontal net force, horizontal acceleration is zero (a_x = 0) and horizontal velocity remains constant.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q47",
        prompt = "47. A projectile is thrown from a level ground with an initial velocity v₀ making an angle of θ above the horizontal. If the maximum height covered by the projectile is H, then what is the horizontal range of the projectile in terms of H and θ?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "(H tan θ) / 4",
            "H / tan θ",
            "H / (4 tan θ)",
            "4H / tan θ",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Projectile Range & Height",
        explanation = "Maximum height is H = (v₀² sin²θ) / (2g), and horizontal range is R = (v₀² sin 2θ) / g = (2v₀² sin θ cos θ) / g.\nTaking the ratio R / H:\nR / H = [(2v₀² sin θ cos θ) / g] / [(v₀² sin²θ) / (2g)] = (4 cos θ) / sin θ = 4 / tan θ.\nTherefore, R = 4H / tan θ.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q48",
        prompt = "48. Four point masses m₁ = 4 kg, m₂ = 1 kg, m₃ = 3 kg and m₄ = 5 kg are attached to a massless rod which lays on the x-axis as shown in the figure (m₄ at −4 m, m₃ at 0 m, m₂ at 2 m, m₁ at 5 m). How much is the moment of inertia of the system about the y-axis?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "184 kg·m²",
            "187 kg·m²",
            "84 kg·m²",
            "190 kg·m²",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Rotational Dynamics",
        diagramId = "q48_moment_of_inertia",
        explanation = "The moment of inertia about the y-axis is I = ∑ mᵢxᵢ²:\n• m₁: 4 kg × (5 m)² = 4 × 25 = 100 kg·m²\n• m₂: 1 kg × (2 m)² = 1 × 4 = 4 kg·m²\n• m₃: 3 kg × (0 m)² = 0 kg·m²\n• m₄: 5 kg × (−4 m)² = 5 × 16 = 80 kg·m²\nTotal I = 100 + 4 + 0 + 80 = 184 kg·m².",
    ),
    ExamQuestion(
        id = "ee2017_phys_q49",
        prompt = "49. The flow rate of a fluid is defined as",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the speed with which the fluid flowing through a pipe.",
            "the volume of the fluid crossing an area per unit time taken.",
            "the rate of change of the speed with which fluid flowing through a pipe.",
            "the mass of the fluid crossing an area per unit time taken.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Fluid Dynamics",
        explanation = "Volume flow rate (Q) is defined as the volume (V) of fluid passing through a given cross-sectional area per unit time (t): Q = V / t = A·v, measured in m³/s.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q50",
        prompt = "50. At normal condition, solids are almost incompressible compared to liquids and gases. The reason is that",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "their atoms are relatively fixed distance apart and held together.",
            "their atoms are free to slide about and interact with neighbors.",
            "there is much space and little force between atoms.",
            "their atoms vibrate and free to move.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "States of Matter",
        explanation = "In solids, atoms or molecules are tightly packed in fixed equilibrium positions by strong intermolecular forces, leaving virtually no empty space to compress them closer together.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q51",
        prompt = "51. Which of the following statements is correct about magnets?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Like electric charges, magnetic poles exist in a single isolated form.",
            "The north pole of one magnet repels the south pole of another magnet.",
            "If you cut a bar magnet into two, each piece has both north and south poles.",
            "Unlike permanent magnets, electromagnets are magnets without poles.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Magnetism",
        explanation = "Magnetic monopoles do not exist in nature; magnetic poles always occur in north-south pairs. Cutting a magnet into smaller pieces creates new north and south poles on each piece.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q52",
        prompt = "52. A wheel of radius r = 50 cm, rotates about a fixed perpendicular axis that passes through its center. If the angular speed is ω = 200 rad/s, how much is the tangential speed of a point on the rim of the wheel?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "800 m/s",
            "10,000 m/s",
            "100 m/s",
            "80,000 m/s",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Rotational Kinematics",
        explanation = "Convert radius to meters: r = 50 cm = 0.50 m. Tangential speed is v = r·ω = 0.50 m × 200 rad/s = 100 m/s.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q53",
        prompt = "53. Suppose your mass is measured to be 50 kg. If your friend having a mass of 55 kg is at a distance 2 m apart from you, what is the magnitude of gravitational force between you and your friend?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "9.2 × 10⁻¹¹ N",
            "9.2 × 10⁻⁸ N",
            "4.6 × 10⁻¹¹ N",
            "4.6 × 10⁻⁸ N",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Universal Gravitation",
        explanation = "By Newton's law of universal gravitation, F = G·m₁·m₂ / r² where G ≈ 6.67 × 10⁻¹¹ N·m²/kg²:\nF = (6.67 × 10⁻¹¹ × 50 × 55) / 2² = (6.67 × 10⁻¹¹ × 2750) / 4 ≈ 4.59 × 10⁻⁸ N ≈ 4.6 × 10⁻⁸ N.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q54",
        prompt = "54. A 10 N force is applied to the smaller circular piston of a hydraulic lift of radius 0.1 m to lift a 2500 N load placed on the larger piston. What is the area of the larger piston?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "0.25 m²",
            "2.50 m²",
            "7.85 m²",
            "3.14 m²",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Pascal's Principle",
        explanation = "By Pascal's principle, F₁ / A₁ = F₂ / A₂. First find the area of the smaller piston: A₁ = πr₁² = 3.14 × (0.1 m)² = 0.0314 m².\nThen A₂ = A₁ × (F₂ / F₁) = 0.0314 m² × (2500 N / 10 N) = 0.0314 × 250 = 7.85 m².",
    ),
    ExamQuestion(
        id = "ee2017_phys_q55",
        prompt = "55. The magnetic field created by a long straight current carrying wire",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "is directly proportional to the distance from the wire.",
            "is inversely proportional to the current in the wire.",
            "is directed in the same direction as the current.",
            "forms circular pattern around the wire.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Magnetic Fields",
        explanation = "According to Biot-Savart / Ampère's law (B = μ₀I / 2πr), the magnetic field around a long straight wire forms concentric circles perpendicular to the wire, with direction given by the right-hand grip rule.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q56",
        prompt = "56. What will happen on a pure semiconductor when it is doped by group III element?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It becomes N-type semiconductor.",
            "It becomes P-type semiconductor.",
            "It becomes intrinsic semiconductor.",
            "It gets extra free electrons.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Semiconductors",
        explanation = "Group III elements (trivalent impurities such as boron, aluminum, or gallium) have 3 valence electrons. When added to a pure (intrinsic) group IV semiconductor like silicon, they create electron deficiencies ('holes') as majority charge carriers, forming a P-type semiconductor.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q57",
        prompt = "57. We usually use plastic materials to cover metallic wires that carry electricity to protect living things from danger. Which of the following statement correctly describes the nature of the plastic to use for this purpose?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Since it has free electrons, it facilitates the easy flow of electric current in the metallic wires.",
            "Since it has no free electrons, it directs the electrons in the wire to flow in the same direction.",
            "Since every electron in plastic is slightly bound to the parent atom, it becomes poor conductor.",
            "Since every electron in plastic is tightly bound to the parent atom, it becomes poor conductor.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Conductors & Insulators",
        explanation = "Plastics are electrical insulators because their valence electrons are tightly bound to their parent atoms in covalent bonds, leaving virtually no free electrons to conduct electric current.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q58",
        prompt = "58. Which one of the following statements is correct about the current-voltage (I-V) characteristics of a typical semiconductor diode?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The current due to the minority charge carriers is represented in the forward bias region of the I-V curve.",
            "The current due to the majority charge carriers is represented in the reverse bias region of the I-V curve.",
            "The region of the I-V curve that rises very rapidly after the voltage exceeds the cut-in voltage is the forward bias region.",
            "The region of the I-V curve that increases very rapidly after the bias voltage exceeds the breakdown voltage is in the forward bias region.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Semiconductor Diodes",
        explanation = "In forward bias, once the applied voltage overcomes the potential barrier (cut-in/threshold voltage, ~0.7 V for silicon), majority carriers flow easily across the junction and current increases exponentially.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q59",
        prompt = "59. Consider a circuit containing diode and load resistor (R_L) are connected to an AC voltage source as shown in the figure (diode in lower branch pointing right toward R_L). If initially, polarity of 'a' is positive while 'b' is negative,",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "During the first half-cycle, the diode is forward biased and voltage is developed across the load resistor.",
            "During the second half-cycle, the diode is reverse biased and no current flow in the load resistor.",
            "During the second half-cycle, the diode is forward biased and current flows in the load resistor.",
            "During the first half-cycle, the diode is reverse biased and voltage is developed across the load resistor.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "AC Rectifier Circuit",
        diagramId = "q59_rectifier_circuit",
        explanation = "Tracing the circuit: in the first half-cycle ('a' positive, 'b' negative), conventional current tries to leave 'a', pass down through R_L, and return to 'b' from right to left—opposing the diode's arrow (reverse biased, so no current flows). In the second half-cycle ('b' positive, 'a' negative), current leaves 'b' and passes left-to-right through the diode (forward biased), flowing up through R_L to 'a'.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q60",
        prompt = "60. A circular coil is located in a uniform magnetic field of magnitude 0.50 T directed perpendicular to the plane of the coil. If the area of the coil changes with uniform rate, in such a way that it increases by 4.0 × 10⁻³ m² in 2 s, what is the magnitude of the induced electromotive force (emf) in the coil?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "1.0 × 10⁻³ V",
            "4.0 × 10⁻³ V",
            "1.0 × 10³ V",
            "2.5 × 10² V",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Electromagnetic Induction",
        explanation = "By Faraday's law of electromagnetic induction (for N = 1 turn and B perpendicular to the plane, θ = 0°):\n|ε| = ΔΦ / Δt = B · (ΔA / Δt) = 0.50 T × (4.0 × 10⁻³ m² / 2 s) = 0.50 × 2.0 × 10⁻³ = 1.0 × 10⁻³ V.",
    ),
)

fun createPhysics2017Questions(): List<ExamQuestion> =
    createPhysics2017QuestionsPart1() + createPhysics2017QuestionsPart2()
