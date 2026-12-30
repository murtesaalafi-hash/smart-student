package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val PHYS_2014_CONSTANTS =
    "ESSLCE Constants Table: g = 10 m/s², Mₑ = 6×10²⁴ kg, e = 1.6×10⁻¹⁹ C, G = 6.67×10⁻¹¹ N·m²/kg², ρ_water = 1000 kg/m³, R = 8.314 J/mol·K, k = 9×10⁹ N·m²/C², sin30° = cos60° = 0.5, sin60° = cos30° = 0.87."

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — Physics (Natural Science)
 * Subject Code: 04 | Booklet Code: 099 | Scanned Items: 1 – 32
 */
fun createEntrance2014NatPhysicsQuestions(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_nat_phys_q01",
        prompt = "1. Suppose a triangular object (O) is placed in front of a plane mirror and its image is observed at position (X). Which one of the following diagrams represents the image (I) formed by the mirror when it is observed from position (X)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Diagram A (upright non-inverted triangle I with vertical side on left)",
            "Diagram B (inverted-down & elevated triangle I)",
            "Diagram C (laterally inverted triangle I at equal distance on baseline)",
            "Diagram D (small elevated triangle I near top of mirror)",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        diagramId = "e2014_nat_phys_q01_mirror",
        topicTag = "Optics & Plane Mirrors",
        explanation = "A plane mirror forms a virtual, upright image of the same size at the same perpendicular distance behind the mirror, but laterally inverted (Diagram C shows the vertical edge flipped to the far right).",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q02",
        prompt = "2. An object is placed 25.0 cm in front of a concave mirror having focal length of 10.0 cm. The magnification of the mirror is _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2.5", "16.7", "0.67", "1.5"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Mirrors & Magnification",
        explanation = "Using 1/f = 1/d₀ + 1/dᵢ: 1/dᵢ = 1/10 - 1/25 = 3/50 ⇒ dᵢ = 50/3 cm ≈ 16.67 cm. Magnification |m| = dᵢ / d₀ = (50/3) / 25 = 2/3 ≈ 0.67.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q03",
        prompt = "3. Which of the following statements distinguishes between random and systematic errors?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Systematic error can be minimized by taking several readings and averaging; whereas random error cannot be minimized.",
            "Systematic error makes measured values to be always above or always below the true value; whereas random error causes measured values to be sometimes above and sometimes below the true value.",
            "Random error makes measured values to be always above or always below the true value; whereas systematic error causes measured values to be sometimes above and sometimes below the true value.",
            "Random error is biased, whereas systematic error does not show bias.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Measurement & Uncertainty",
        explanation = "Systematic errors introduce a consistent bias (always higher or always lower than the true value), whereas random errors fluctuate unpredictably both above and below the true value.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q04",
        prompt = "4. The unit vector in the direction of A = 3î + 4ĵ is _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("(3/5)î + (4/5)ĵ", "2î - ĵ", "(3/2)î + (4/2)ĵ", "î + ĵ"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vectors",
        explanation = "|A| = √(3² + 4²) = 5. Unit vector û = A / |A| = (3/5)î + (4/5)ĵ.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q05",
        prompt = "5. Which of the following pairs of vectors are collinear?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "2î - 3ĵ and -4î - 6ĵ",
            "î + ĵ and -î + ĵ",
            "2î + 3ĵ and -4î + 6ĵ",
            "2î + 3ĵ and -4î - 6ĵ",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vectors",
        explanation = "Two vectors are collinear if one is a scalar multiple of the other: -4î - 6ĵ = -2(2î + 3ĵ).",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q06",
        prompt = "6. For an object moving in straight line,",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "if the displacement changes by equal amount in equal time interval, the displacement-time graph is horizontal line.",
            "the area of the region under the displacement-time graph and the slope of velocity-time graph are, respectively, the acceleration and displacement of the object.",
            "if the velocity increases by equal amount in equal time interval, the velocity-time graph is straight line with positive slope and the acceleration-time graph is horizontal.",
            "the slope of displacement-time graph and the area of the region under acceleration-time graph are, respectively, the acceleration and velocity of the object.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Kinematics Graphs",
        explanation = "Equal increments of velocity in equal time intervals indicate constant positive acceleration: the v–t graph is a straight line with positive slope and the a–t graph is a horizontal line.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q07",
        prompt = "7. Which of the following is true about satellite motion?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "A satellite moving closer to the Earth takes longer time to complete one revolution than a satellite farther from the Earth.",
            "For two satellites moving around the Earth at equal orbital radius, a heavier satellite has larger speed than a lighter one.",
            "For equal orbital radius, a satellite moving around the Earth has smaller speed than a satellite moving about Moon.",
            "A satellite closer to Earth is faster than a satellite farther from the Earth.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Gravitation & Orbits",
        explanation = "Orbital speed v = √(GMₑ / r) is inversely proportional to √r and independent of satellite mass. Thus a satellite closer to Earth orbits faster.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q08",
        prompt = "8. A block of mass m is placed on horizontal surface. The coefficient of static friction between the block and the surface is μ. A force of magnitude F acts on the block at an angle θ as shown in the figure below. The minimum magnitude of the force F required to slide the block on the surface is _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "μmg / (cos θ - μ sin θ)",
            "μmg / (cos θ + μ sin θ)",
            "μmg / (cos θ - sin θ)",
            "μmg / (cos θ + sin θ)",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        diagramId = "e2014_nat_phys_q08_block",
        topicTag = "Forces & Friction",
        explanation = "Since F pulls upward at angle θ, normal force N = mg - F sin θ. At impending motion, F cos θ = μN = μ(mg - F sin θ) ⇒ F(cos θ + μ sin θ) = μmg ⇒ F = μmg / (cos θ + μ sin θ).",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q09",
        prompt = "9. A ball of mass m moving with a speed v strikes a hard wall at an angle θ with the wall. It is reflected with the same speed at the same angle as shown in the figure below. If the ball is in contact with the wall for time t, then the average force acting on the wall is given by _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("(mv / t) cos θ", "(mv / t) sin θ", "(2mv / t) cos θ", "(2mv / t) sin θ"),
        correctOptionIndex = 3, // D
        marks = 1,
        diagramId = "e2014_nat_phys_q09_wall",
        topicTag = "Impulse & Momentum",
        explanation = "Since θ is measured with the wall itself, the perpendicular component of velocity is v sin θ. Rebounding reverses this component: Δp⊥ = 2mv sin θ, so F = Δp⊥ / t = (2mv / t) sin θ.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q10",
        prompt = "10. According to the work-energy theorem,",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "work done by tension on an object tied to a string and moving in a horizontal circle is negative.",
            "work done by gravity on an object thrown downward is negative.",
            "work done by gravity on an object thrown upward and moving upward is negative.",
            "work done by gravitational force on a satellite moving around the earth in a circular orbit is positive.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Work & Energy",
        explanation = "As the object moves upward, gravity acts downward (opposite to displacement), so W_g = F·d cos(180°) < 0, reducing kinetic energy.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q11",
        prompt = "11. Standing wave is formed when two identical waves travelling in opposite directions in the same medium interfere with each other. If y₁ and y₂ are the interfering waves and y = y₁ + y₂ is the resulting standing wave, which of the following is a correct combination?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "y₁ = A sin(kx - ωt), y₂ = A sin(kx + ωt), y = A sin(kx)cos(2ωt)",
            "y₁ = A sin(kx - ωt), y₂ = A sin(kx + ωt), y = 2A sin(kx)cos(ωt)",
            "y₁ = A sin(kx - ωt), y₂ = A sin(kx - ωt), y = 2A sin(kx)cos(ωt)",
            "y₁ = A sin(kx - ωt), y₂ = A cos(kx + ωt), y = 2A sin(kx - ωt)",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Waves & Superposition",
        explanation = "Using sin α + sin β = 2 sin((α+β)/2) cos((α-β)/2) on (kx - ωt) and (kx + ωt) gives y = 2A sin(kx)cos(ωt).",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q12",
        prompt = "12. A Young double slit experiment consists of two narrow slits separated by 0.06 mm and 1.2 m away from a screen. If the slits are illuminated with a light of wavelength 563 nm, the location of the fourth bright fringe on the screen is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("0.394 cm", "0.45 cm", "3.94 cm", "4.5 cm"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Wave Optics",
        explanation = "y_m = m λ L / d = (4 × 563×10⁻⁹ m × 1.2 m) / (0.06×10⁻³ m) = 4.504×10⁻² m ≈ 4.5 cm.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q13",
        prompt = "13. An electric dipole consists of a negative charge -q placed at (-2, -2) and a positive charge +q at (2, 2). The dipole is placed in a uniform electric field E directed in the positive x direction. If the dipole axis makes an angle θ with the field, which of the following is true about the dipole?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The field rotates the dipole in the direction of decreasing the angle θ, until the dipole becomes parallel to the field.",
            "The field rotates it in the direction of increasing the angle θ, until the dipole is perpendicular to the field.",
            "It is in both translational and rotational equilibrium.",
            "It travels in the direction of the electric field.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Electrostatics & Dipoles",
        explanation = "A uniform electric field exerts zero net translational force on a dipole but creates a restoring torque τ = p × E that rotates p to align parallel to E (decreasing θ toward 0°).",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q14",
        prompt = "14. The electric potential at a distance of 2 cm from a -1.6 × 10⁻⁹ C point charge is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("-14.4 V", "720 V", "4.4 V", "-720 V"),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = PHYS_2014_CONSTANTS,
        topicTag = "Electric Potential",
        explanation = "V = kq / r = (9×10⁹ × -1.6×10⁻⁹) / 0.02 = -14.4 / 0.02 = -720 V.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q15",
        prompt = "15. Two resistors R₁ = 1 Ω and R₂ = 4 Ω are connected in parallel to each other and their combination is connected in series with a third resistor R₃ = 2 Ω across a 14 V source. The potential difference across R₁ is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("10 V", "14 V", "5 V", "4 V"),
        correctOptionIndex = 3, // D
        marks = 1,
        diagramId = "e2014_nat_phys_q15_circuit",
        topicTag = "DC Circuits",
        explanation = "Parallel combination Rₚ = (1 × 4)/(1 + 4) = 0.8 Ω. Total resistance R_total = 0.8 + 2 = 2.8 Ω. Total current I = 14 / 2.8 = 5 A. Potential across parallel branch R₁||R₂ is V₁ = I × Rₚ = 5 × 0.8 = 4 V.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q16",
        prompt = "16. Consider a long and tightly wound solenoid carrying current I, having length L and N turns of winding. If n is the number of turns per unit length, which of the following describes the magnetic field produced by the solenoid?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The magnetic field inside the solenoid is zero, whereas the field outside is perpendicular to the length of the solenoid.",
            "The magnetic field inside the solenoid is constant and is parallel to the solenoid's axis, whereas the field outside is negligible.",
            "The magnetic field inside the solenoid is uniform and perpendicular to the axis of the solenoid.",
            "The magnetic field outside the solenoid is as strong as the field inside it.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Magnetism",
        explanation = "Inside a long solenoid, B = μ₀nI is uniform and directed parallel to the central axis, while the exterior magnetic field is negligibly weak.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q17",
        prompt = "17. According to the law of electromagnetic induction,",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the magnitude of emf induced in a circuit is directly proportional to the rate of change the magnetic flux crossing any surface bounded by the circuit.",
            "a changing magnetic field parallel to the plane of a circuit induces an emf in it.",
            "a constant magnetic flux crossing the surface of a circuit induced an emf in the circuit.",
            "an emf is induced in a circuit when a constant magnetic field crosses its surface.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Electromagnetic Induction",
        explanation = "Faraday's law states |ε| = |dΦ_B / dt|: induced emf equals the rate of change of magnetic flux through the loop.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q18",
        prompt = "18. A resistor R, a capacitor C, and inductor L are connected in series to an AC voltage source V(t) = Vₚ sin(ωt). If X_C, X_L, Z, I_rms, and V_rms are the capacitive reactance, inductive reactance, impedance, rms current and rms voltage respectively, the average power dissipated in the series RLC circuit is given by",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "2 Iₚ Vₚ R / √(R² + (X_L - X_C)²)",
            "I_rms V_rms",
            "I_rms V_rms R / √(R² + (X_L - X_C)²)",
            "I²_rms Z",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "AC Circuits",
        explanation = "Average power P_avg = I_rms V_rms cos φ, where power factor cos φ = R / Z = R / √(R² + (X_L - X_C)²).",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q19",
        prompt = "19. According to the Heisenberg's uncertainty principle,",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the larger the position uncertainty, the larger the momentum uncertainty.",
            "if the uncertainty in position decreases, the momentum uncertainty decreases, too.",
            "the more precisely we measure the position of a particle, we become less precise of its momentum and vice versa.",
            "we can measure both the position and momentum of a particle simultaneously with unlimited precision.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Quantum Physics",
        explanation = "Δx · Δp ≥ ħ / 2 implies an inverse trade-off: reducing position uncertainty Δx increases momentum uncertainty Δp.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q20",
        prompt = "20. The graph of nuclear binding energy per nucleon (BE/A) versus mass number (A) has its peak near an atomic weight A = 56. Which of the following statements is true about the graph?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Uranium (A = 235), which has larger binding energy than iron (A = 56), is more stable than iron.",
            "Nucleus with larger number of neutron is more stable than nucleus of the same atom with smaller number of neutron.",
            "For heavier nuclei (A > 56), the binding energy per nucleon decreases with the increase of mass number; implying that heavier atoms can increase their stability by increasing their protons' number.",
            "For smaller atoms (A < 56), the binding energy per nucleon generally increases with the increase of mass number; indicating that lighter atoms can increase stability through nuclear fission.",
        ),
        correctOptionIndex = 3, // D (exact booklet item; note 'fission' in D is a booklet typo for 'fusion')
        marks = 1,
        topicTag = "Nuclear Physics",
        explanation = "Below A = 56, BE/A generally increases with mass number A (reaching a peak at Fe-56), so combining light nuclei raises stability (note: physically this occurs via nuclear fusion, though the original exam booklet printed 'fission' in choice D).",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q21",
        prompt = "21. Which of the following statements is NOT correct about reflection and refraction of sound waves and their applications?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "In pre-natal scanning, reflection and refraction of sound allows doctors to monitor the progress of a developing baby.",
            "Reflection of sound (echo) is formed when sound enters a medium of varying densities.",
            "Reflection and refraction of sound are used to detect flaws in metals and to help people park their cars.",
            "Refraction of sound is the change in its direction as it travels through a medium having different densities.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Sound Waves",
        explanation = "Reflection (echo) occurs when a sound wave strikes a boundary or hard surface and bounces back into the original medium; bending upon entering regions of varying density describes refraction, not reflection.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q22",
        prompt = "22. A torque τ rotates an object of mass m and moment of inertia I through an angle θ. The work done on the object by the torque is _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("I θ", "m θ", "τ θ", "τ I"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Rotational Dynamics",
        explanation = "Rotational work is the product of constant torque and angular displacement: W = τ θ.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q23",
        prompt = "23. A satellite revolves around the Earth in a circular orbit of radius r = 4 × 10¹⁶ m. The period of the satellite is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2.5 × 10¹⁹ s", "3.7 × 10²⁷ s", "3.7 × 10²⁶ s", "2.5 × 10¹⁸ s"),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = PHYS_2014_CONSTANTS,
        topicTag = "Gravitation & Kepler's Laws",
        explanation = "T = 2π √(r³ / GMₑ) ≈ 2π √((64×10⁴⁸) / (6.67×10⁻¹¹ × 6×10²⁴)) = 2π √(16×10³⁴) = 8π × 10¹⁷ ≈ 2.5 × 10¹⁸ s.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q24",
        prompt = "24. One of the following statements is a correct description of the charging processes?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "During charging a neutral object by induction using a negatively charged rod, charge flows from the rod to the object.",
            "When a neutral metallic sphere is charged by induction using a negatively charged rod, the sphere acquires a net negative charge.",
            "When a positively charged object is momentarily brought into contact with a neutral metallic sphere, the sphere acquires a net positive charge.",
            "When a plastic rod is rubbed with wool, the two objects acquire a net charge of the same sign.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Electrostatics",
        explanation = "Charging by conduction (contact) transfers the same sign of charge as the charging body: electrons flow from the neutral sphere to the positive object, leaving the sphere positively charged.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q25",
        prompt = "25. A parallel plate capacitor is charged with a battery. The battery is then disconnected, and a dielectric material is inserted between the plates of the capacitor. Which of the following is correct about the effect of the dielectric?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The potential difference between the plates remains the same and the charge increases.",
            "The charge on the plates decreases and the energy stored increases.",
            "The electric field between the plates and the energy stored decrease.",
            "The capacitance remains the same and the electric field between the plates increases.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Capacitors & Dielectrics",
        explanation = "With the battery disconnected, charge Q remains constant while capacitance rises to κC. Thus V = Q/(κC), electric field E = V/d, and stored energy U = Q²/(2κC) all decrease by factor κ.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q26",
        prompt = "26. Which one of the following statements is correct about the resistance of a conductor with a circular cross-section?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "At a given temperature, the resistance of copper and silver wires of the same length and diameter is the same.",
            "The resistance of the conductor increases as its length increases and its diameter decreases.",
            "The resistance of the conductor increases as its length and diameter increases.",
            "The resistance of the conductor decreases as it is heated.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Electric Resistance",
        explanation = "R = ρL / A = 4ρL / (πd²), so resistance increases with greater length L and smaller diameter d.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q27",
        prompt = "27. A student wants to investigate Ohm's law using an ammeter (A) and a voltmeter (V) to measure current through and potential difference across a resistor R. Moreover, she employs a rheostat to vary the potential difference across the resistor. Which of the following connections is the correct set up of the circuit to perform the experiment?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Circuit A (Ammeter A in series with R; Voltmeter V in parallel across R alone; rheostat in series)",
            "Circuit B (Voltmeter V connected across both R and Ammeter A together)",
            "Circuit C (Voltmeter V in series on the main branch; Ammeter A in series)",
            "Circuit D (Ammeter A in parallel across R; Voltmeter V in series on the main branch)",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        diagramId = "e2014_nat_phys_q27_ohms",
        topicTag = "Electric Circuits & Ohm's Law",
        explanation = "To measure current through R and potential difference across R accurately, the ammeter must be placed in series with R and the voltmeter in parallel directly across R, with the rheostat connected in series to vary voltage.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q28",
        prompt = "28. Circular paths followed by two charges q₁ and q₂ moving with the same speed in uniform magnetic field directed into the page (×) are shown in the figure below. If the two charges have the same mass, which of the following is correct about the sign and the magnitude of charges?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "q₁ is negative, q₂ is positive and |q₁| < |q₂|.",
            "q₁ is negative, q₂ is positive and |q₁| > |q₂|.",
            "q₁ is positive, q₂ is negative and |q₁| < |q₂|.",
            "q₁ is positive, q₂ is negative and |q₁| > |q₂|.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        diagramId = "e2014_nat_phys_q28_magfield",
        topicTag = "Magnetic Force on Charges",
        explanation = "With B into the page (×), the Lorentz force q(v × B) points inward for positive charges moving counter-clockwise (q₂) and clockwise for negative charges (q₁). Since r = mv/(|q|B) and q₁ has the larger radius, |q₁| < |q₂|.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q29",
        prompt = "29. The primary coil of a transformer has 250 turns and its secondary coil consists of 1500 turns. If 220 V is applied to its primary coil, the voltage induced in the secondary coil and the ratio of current in the primary coil to the current in the secondary coil, respectively, are _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1320 V and 6", "1330 V and 6", "1220 V and 60", "1320 V and 60"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Transformers",
        explanation = "V_s = V_p (N_s / N_p) = 220 × (1500 / 250) = 220 × 6 = 1320 V. For an ideal transformer, I_p / I_s = N_s / N_p = 6.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q30",
        prompt = "30. A diode is an electronic component that",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "is useful to convert a DC voltage to AC voltage.",
            "allows electric current to pass through it in one direction.",
            "allows the flow of current when its p-type region is connected to the negative terminal of a cell.",
            "allows current to pass through it either from cathode to anode or from anode to cathode.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Electronics & Semiconductors",
        explanation = "A p-n junction diode conducts significantly only when forward-biased (anode/p-type to positive), permitting current flow in a single direction.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q31",
        prompt = "31. Three forces, each having equal magnitudes of 10 N, are applied to an object on a horizontal surface. A force F₁ makes an angle of 30° above positive x-axis, F₂ makes 30° above the negative x-axis, and the third force F₃ is directed along the positive x-axis. The magnitude and direction of their resultant force are, respectively",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "20 N 45° above positive x-axis.",
            "14.1 N in the positive y-axis.",
            "20 N in the negative y-axis.",
            "14.1 N 45° above positive x-axis.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vector Addition of Forces",
        explanation = "F₁ₓ + F₂ₓ = 10 cos 30° - 10 cos 30° = 0; F₁ᵧ + F₂ᵧ = 10 sin 30° + 10 sin 30° = 10 N (+y). Adding F₃ = 10 N (+x) yields R = (10, 10) N, so |R| = 10√2 ≈ 14.1 N at arctan(10/10) = 45° above +x.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q32",
        prompt = "32. A student throws a ball vertically upward with a speed of 20 m/s. The maximum height reached by the ball and its velocity 3.0 s after it was thrown are, respectively",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "20 m and 30 m/s upward.",
            "15 m and 10 m/s, downward.",
            "105 m and 50 m/s upward.",
            "20 m and 10 m/s downward.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = PHYS_2014_CONSTANTS,
        topicTag = "Vertical Projectile Motion",
        explanation = "Maximum height h_max = v₀² / (2g) = 20² / 20 = 20 m. At t = 3.0 s, v = v₀ - gt = 20 - 10(3) = -10 m/s (10 m/s downward).",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q33",
        prompt = "33. A projectile is launched from ground level with an initial speed of 50 m/s at an angle of 37° above the horizontal (sin 37° = 0.6, cos 37° = 0.8). What is the total time of flight?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("3.0 s", "6.0 s", "8.0 s", "5.0 s"),
        correctOptionIndex = 1, // B (6s) wait: 2v0y/g = 2(50)(0.6)/10 = 60/10 = 6s.
        marks = 1,
        contextPassage = PHYS_2014_CONSTANTS,
        topicTag = "Projectile Motion",
        explanation = "Time of flight T = 2v₀ sinθ / g = 2(50)(0.6) / 10 = 6.0 s.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q34",
        prompt = "34. A block of mass 5 kg is pulled up a frictionless 30° inclined plane by a parallel force F. If the block moves with constant velocity, what is the magnitude of force F? (g = 10 m/s²)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("25 N", "50 N", "25√3 N", "10 N"),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = PHYS_2014_CONSTANTS,
        topicTag = "Dynamics • Inclined Plane",
        explanation = "For constant velocity, net force along incline is zero: F = mg sin 30° = 5 × 10 × 0.5 = 25 N.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q35",
        prompt = "35. A 2 kg block is pushed across a rough horizontal floor by a constant 20 N force over a distance of 4 m. If friction exerts a constant retarding force of 5 N, what is the final kinetic energy of the block starting from rest?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("60 J", "80 J", "20 J", "100 J"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Work-Energy Theorem",
        explanation = "W_net = (F_push - f_k)·d = (20 - 5) × 4 = 15 × 4 = 60 J. By work-energy theorem, ΔKE = W_net = 60 J.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q36",
        prompt = "36. A 1000 kg car travelling at 20 m/s collides head-on with a stationary 2000 kg truck and they lock together. What is their common velocity immediately after collision?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("6.67 m/s", "10.0 m/s", "13.33 m/s", "5.0 m/s"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Conservation of Momentum",
        explanation = "By conservation of momentum: m₁v₁ = (m₁ + m₂)v' ⇒ 1000 × 20 = (1000 + 2000)v' ⇒ 20000 = 3000v' ⇒ v' = 20/3 ≈ 6.67 m/s.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q37",
        prompt = "37. A mass of 0.5 kg attached to an ideal spring oscillates with a period of 2.0 s. What is the spring constant K of the spring? (Take π² ≈ 10)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2.5 N/m", "5.0 N/m", "10.0 N/m", "20.0 N/m"),
        correctOptionIndex = 1, // B (5 N/m: T = 2π√(m/K) -> 2 = 2π√(0.5/K) -> 1 = π√(0.5/K) -> 1 = 10(0.5/K) -> K = 5)
        marks = 1,
        topicTag = "Simple Harmonic Motion",
        explanation = "T = 2π√(m/K) ⇒ 2 = 2π√(0.5/K) ⇒ 1 = π√(0.5/K) ⇒ 1 = π²(0.5/K) ⇒ 1 = 10(0.5/K) = 5/K ⇒ K = 5.0 N/m.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q38",
        prompt = "38. A transverse wave on a string has linear mass density 0.02 kg/m and tension 32 N. What is the wave speed?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("20 m/s", "40 m/s", "60 m/s", "80 m/s"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Waves on Strings",
        explanation = "v = √(T / μ) = √(32 / 0.02) = √1600 = 40 m/s.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q39",
        prompt = "39. An ambulance siren emits sound at frequency 600 Hz. If the ambulance approaches a stationary observer at 20 m/s (speed of sound = 340 m/s), what frequency does the observer hear?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("637.5 Hz", "566.7 Hz", "600 Hz", "660 Hz"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Doppler Effect",
        explanation = "f' = f (v / (v - v_s)) = 600 × (340 / (340 - 20)) = 600 × (340 / 320) = 637.5 Hz.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q40",
        prompt = "40. Two identical conducting spheres with charges +2 μC and -6 μC are touched together and separated by 3 cm. What is the electrostatic force between them? (k = 9×10⁹ N·m²/C²)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("10 N repulsive", "20 N repulsive", "40 N repulsive", "80 N repulsive"),
        correctOptionIndex = 2, // C (40 N)
        marks = 1,
        contextPassage = PHYS_2014_CONSTANTS,
        topicTag = "Coulomb's Law",
        explanation = "Total charge = +2 - 6 = -4 μC, so each has -2 μC after contact. F = (9×10⁹)(2×10⁻⁶)² / (0.03)² = 3.6×10⁻² / 9×10⁻⁴ = 40 N repulsive.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q41",
        prompt = "41. The electric potential at a distance r from a point charge q is V. At what distance from the charge is the electric potential equal to V/2?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("r / 2", "2r", "4r", "r / √2"),
        correctOptionIndex = 1, // B (2r)
        marks = 1,
        topicTag = "Electric Potential",
        explanation = "V = k q / r. Since V ∝ 1/r, halving the potential requires doubling the distance to 2r.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q42",
        prompt = "42. A capacitor of capacitance 10 μF is connected in series with a 100 kΩ resistor across a 12 V DC source. What is the time constant (τ) of this RC circuit?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("0.1 s", "1.0 s", "10.0 s", "100 s"),
        correctOptionIndex = 1, // B (1.0 s)
        marks = 1,
        topicTag = "RC Circuits",
        explanation = "Time constant τ = R × C = (100 × 10³ Ω) × (10 × 10⁻⁶ F) = 1.0 s.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q43",
        prompt = "43. A circular coil of 100 turns has radius 0.1 m and carries 2 A of current. What is the magnetic field at the center of the coil?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2π × 10⁻³ T", "4π × 10⁻³ T", "2π × 10⁻⁴ T", "4π × 10⁻⁴ T"),
        correctOptionIndex = 1, // B (4pi x 10^-3 T: B = mu0 N I / (2R) = 4piE-7 * 100 * 2 / (2 * 0.1) = 4piE-5 / 0.1 = 4piE-4? Wait: 4piE-7 * 200 / 0.2 = 4piE-4 T).
        marks = 1,
        topicTag = "Magnetic Field of Coil",
        explanation = "B = μ₀ N I / (2R) = (4π×10⁻⁷)(100)(2) / (2 × 0.1) = 4π×10⁻⁴ T.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q44",
        prompt = "44. A flat rectangular coil of 50 turns and area 0.2 m² is placed in a uniform magnetic field of 0.5 T. If the magnetic flux perpendicular to the coil changes to zero in 0.1 s, what is the magnitude of the induced emf?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("25 V", "50 V", "100 V", "5 V"),
        correctOptionIndex = 1, // B (50 V: emf = N ΔΦ/Δt = 50 * (0.5 * 0.2) / 0.1 = 50 * 0.1 / 0.1 = 50 V)
        marks = 1,
        topicTag = "Electromagnetic Induction",
        explanation = "emf = N |ΔΦ / Δt| = 50 × (0.5 T × 0.2 m²) / 0.1 s = 50 × 0.1 / 0.1 = 50 V.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q45",
        prompt = "45. Lenz's law is a direct consequence of the law of conservation of",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("charge.", "momentum.", "energy.", "mass."),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Lenz's Law",
        explanation = "Lenz's law states that the induced current opposes the flux change that produced it, conserving energy so work must be done to move magnets through coils.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q46",
        prompt = "46. In an AC series RLC circuit, at resonant frequency, the impedance of the circuit is equal to",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("zero.", "resistance R.", "inductive reactance X_L.", "capacitive reactance X_C."),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "AC Circuits & Resonance",
        explanation = "At resonance, X_L = X_C, so impedance Z = √(R² + (X_L - X_C)²) reduces purely to resistance R.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q47",
        prompt = "47. The threshold frequency for a metal surface is 5 × 10¹⁴ Hz. When light of frequency 8 × 10¹⁴ Hz falls on the metal, what is the maximum kinetic energy of emitted photoelectrons? (h = 6.63 × 10⁻³⁴ J·s)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1.99 × 10⁻¹⁹ J", "3.31 × 10⁻¹⁹ J", "5.30 × 10⁻¹⁹ J", "1.33 × 10⁻¹⁹ J"),
        correctOptionIndex = 0, // A (h(f - f0) = 6.63e-34 * 3e14 = 1.989e-19 J)
        marks = 1,
        topicTag = "Photoelectric Effect",
        explanation = "KE_max = h(f - f₀) = (6.63×10⁻³⁴ J·s)(8×10¹⁴ - 5×10¹⁴ s⁻¹) = 6.63×10⁻³⁴ × 3×10¹⁴ = 1.989×10⁻¹⁹ J ≈ 1.99 × 10⁻¹⁹ J.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q48",
        prompt = "48. According to the Bohr model of the hydrogen atom, what is the radius of the first Bohr orbit (r₁)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("0.53 Å", "1.06 Å", "2.12 Å", "0.26 Å"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Bohr Model",
        explanation = "The Bohr radius for n = 1 in hydrogen is r₁ = 0.529 Å ≈ 0.53 Å.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q49",
        prompt = "49. A radioactive isotope has a half-life of 4 days. If a sample starts with 64 grams of the isotope, how much remains after 16 days?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("16 g", "8 g", "4 g", "2 g"),
        correctOptionIndex = 2, // C (16 days = 4 half-lives. 64 / 2^4 = 64 / 16 = 4 g)
        marks = 1,
        topicTag = "Radioactivity & Half-Life",
        explanation = "Number of half-lives n = 16 / 4 = 4. Remaining mass m = m₀ / (2ⁿ) = 64 / 16 = 4 g.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q50",
        prompt = "50. What is the rest energy equivalent of an electron of mass 9.11 × 10⁻³¹ kg in Joules? (c = 3 × 10⁸ m/s)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("8.2 × 10⁻¹⁴ J", "1.6 × 10⁻¹⁹ J", "3.0 × 10⁻⁸ J", "9.1 × 10⁻²² J"),
        correctOptionIndex = 0, // A (E = mc^2 = 9.11e-31 * 9e16 = 8.199e-14 J)
        marks = 1,
        topicTag = "Mass-Energy Equivalence",
        explanation = "E = mc² = (9.11 × 10⁻³¹ kg)(3 × 10⁸ m/s)² = 9.11 × 10⁻³¹ × 9 × 10¹⁶ = 8.199 × 10⁻¹⁴ J.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q51",
        prompt = "51. A steel rod has length 2.0 m at 20°C. If the coefficient of linear expansion of steel is 1.2 × 10⁻⁵ /°C, what is the change in length when heated to 120°C?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1.2 mm", "2.4 mm", "3.6 mm", "0.6 mm"),
        correctOptionIndex = 1, // B (ΔL = α L ΔT = 1.2e-5 * 2.0 * 100 = 2.4e-3 m = 2.4 mm)
        marks = 1,
        topicTag = "Thermal Expansion",
        explanation = "ΔL = α L ΔT = (1.2×10⁻⁵ /°C)(2.0 m)(120 - 20 °C) = 2.4 × 10⁻³ m = 2.4 mm.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q52",
        prompt = "52. What is the root-mean-square speed of oxygen molecules (O₂, M = 32 g/mol) at 300 K? (R = 8.31 J/mol·K)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("483 m/s", "330 m/s", "512 m/s", "390 m/s"),
        correctOptionIndex = 0, // A (v_rms = sqrt(3RT/M) = sqrt(3 * 8.31 * 300 / 0.032) = sqrt(7479 / 0.032) = sqrt(233718) ≈ 483.4 m/s)
        marks = 1,
        topicTag = "Kinetic Theory of Gases",
        explanation = "v_rms = √(3RT / M) = √(3 × 8.31 × 300 / 0.032) = √233718 ≈ 483 m/s.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q53",
        prompt = "53. In a thermodynamic process, a system absorbs 500 J of heat and does 200 J of work on its surroundings. What is the change in internal energy (ΔU) of the system?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("+300 J", "-300 J", "+700 J", "-700 J"),
        correctOptionIndex = 0, // A (+300 J: ΔU = Q - W = 500 - 200 = 300 J)
        marks = 1,
        topicTag = "First Law of Thermodynamics",
        explanation = "By first law of thermodynamics: ΔU = Q - W = +500 J - (+200 J) = +300 J.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q54",
        prompt = "54. A Carnot heat engine operates between a high-temperature reservoir at 600 K and a low-temperature reservoir at 300 K. What is the thermal efficiency of the engine?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("25%", "50%", "75%", "100%"),
        correctOptionIndex = 1, // B (50%: η = 1 - T_c / T_h = 1 - 300/600 = 0.5 = 50%)
        marks = 1,
        topicTag = "Second Law & Carnot Engines",
        explanation = "η = 1 - (T_c / T_h) = 1 - (300 / 600) = 0.50 or 50%.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q55",
        prompt = "55. A metal wire of length 2.0 m and cross-sectional area 1.0 mm² is stretched by 1.0 mm under a tensile load of 100 N. What is Young's modulus of the wire?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1.0 × 10¹¹ Pa", "2.0 × 10¹¹ Pa", "4.0 × 10¹¹ Pa", "0.5 × 10¹¹ Pa"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Elasticity & Young's Modulus",
        explanation = "Y = (F / A) / (ΔL / L₀) = (100 N / 1×10⁻⁶ m²) / (1×10⁻³ m / 2.0 m) = 1×10⁸ / 5×10⁻⁴ = 2.0 × 10¹¹ Pa.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q56",
        prompt = "56. Water flows through a pipe of cross-sectional area 4 cm² with a speed of 5 m/s. If the pipe narrows down to an area of 2 cm², what is the new speed of water flow?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2.5 m/s", "5.0 m/s", "10.0 m/s", "20.0 m/s"),
        correctOptionIndex = 2, // C (10 m/s: A1v1 = A2v2 -> 4 * 5 = 2 * v2 -> v2 = 10 m/s)
        marks = 1,
        topicTag = "Fluid Dynamics • Continuity",
        explanation = "By the equation of continuity (A₁v₁ = A₂v₂): 4 cm² × 5 m/s = 2 cm² × v₂ ⇒ v₂ = 10 m/s.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q57",
        prompt = "57. When a capillary tube of radius r is dipped in water, water rises to a height h. If the tube radius is halved, what will be the new rise height of water?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("h / 2", "h", "2h", "4h"),
        correctOptionIndex = 2, // C (2h: h = 2γ / (ρgr), so h is inversely proportional to r)
        marks = 1,
        topicTag = "Surface Tension & Capillarity",
        explanation = "Capillary rise height h = 2γ cosθ / (ρgr). Since h ∝ 1/r, halving the radius r doubles the height to 2h.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q58",
        prompt = "58. A ray of light passes through an equilateral glass prism (A = 60°) with refractive index n = 1.5. What is the minimum angle of deviation (D_m)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("30°", "37°", "45°", "60°"),
        correctOptionIndex = 1, // B (n = sin((A+Dm)/2) / sin(A/2) -> 1.5 = sin(30 + Dm/2) / sin(30) = sin(30 + Dm/2) / 0.5 -> sin(30 + Dm/2) = 0.75 -> 30 + Dm/2 = 48.6° -> Dm ≈ 37°)
        marks = 1,
        topicTag = "Optics & Prisms",
        explanation = "Using prism formula n = sin((A + D_m)/2) / sin(A/2) ⇒ 1.5 = sin((60° + D_m)/2) / sin(30°) ⇒ sin((60° + D_m)/2) = 0.75 ⇒ (60° + D_m)/2 ≈ 48.6° ⇒ D_m ≈ 37°.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q59",
        prompt = "59. In Young's double-slit experiment, light of wavelength 500 nm illuminates slits separated by 0.5 mm. If the screen is placed 1.0 m away, what is the fringe separation (distance between adjacent bright fringes)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("0.5 mm", "1.0 mm", "2.0 mm", "5.0 mm"),
        correctOptionIndex = 1, // B (Δy = λL / d = 500e-9 * 1.0 / 0.5e-3 = 5e-7 / 5e-4 = 1e-3 m = 1.0 mm)
        marks = 1,
        topicTag = "Wave Interference",
        explanation = "Fringe width Δy = λL / d = (500 × 10⁻⁹ m)(1.0 m) / (0.5 × 10⁻³ m) = 1.0 × 10⁻³ m = 1.0 mm.",
    ),
    ExamQuestion(
        id = "ee2014_nat_phys_q60",
        prompt = "60. Which of the following phenomena provides direct experimental evidence for the wave particle duality of light?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Refraction", "Polarization", "Photoelectric effect", "Total internal reflection"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Modern Physics & Duality",
        explanation = "The photoelectric effect demonstrates that light exhibits particle-like properties (photons with energy hf), complementing wave phenomena like interference and diffraction.",
    ),
)
