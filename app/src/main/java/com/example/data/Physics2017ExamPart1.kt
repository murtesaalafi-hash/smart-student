package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

/**
 * Ethiopian Education Physics Entrance Exam — 2017 E.C.
 * Subject Code: 04 (Physics) | Booklet Code: 321 | Questions 1 – 30
 */
fun createPhysics2017QuestionsPart1(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2017_phys_q01",
        prompt = "1. Vector quantities are represented by",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "magnitude and direction.",
            "direction only.",
            "magnitude only.",
            "dimensionless values.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vectors & Scalars",
        explanation = "Physical quantities are divided into scalars and vectors. A scalar quantity is completely described by its magnitude (numerical value and unit) alone, such as mass or temperature. A vector quantity requires both magnitude and direction for its complete specification, such as displacement, velocity, acceleration, and force.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q02",
        prompt = "2. According to Newton's first law, an object that is in motion continues its state of motion with",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "a decreasing speed if the resultant force exerted on it is zero.",
            "constant velocity if the resultant force exerted on it is not zero.",
            "an increasing speed if the resultant force exerted on it is not zero.",
            "constant velocity if the resultant force exerted on it is zero.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Newton's Laws",
        explanation = "Newton's First Law of Motion (Law of Inertia) states that an object remains at rest, or continues moving in a straight line at a constant velocity, unless acted upon by a non-zero net (resultant) external force. When the resultant force is zero (∑F = 0), acceleration is zero, so velocity remains constant in both speed and direction.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q03",
        prompt = "3. Which of the following correctly describes the difference between distance and displacement?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Distance can be described both in magnitude and direction, while displacement is described only by magnitude.",
            "Distance depends on the initial and final points, while displacement depends on the path followed by a moving body.",
            "Distance is always greater than or equal to the magnitude of displacement, while the magnitude of the displacement is always less than or equal to distance.",
            "Distance has either positive or negative values, while displacement has only positive value.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Kinematics",
        explanation = "Distance is the total path length traveled by an object (a non-negative scalar), whereas displacement is the shortest straight-line vector from the initial position to the final position. Because a straight line is the shortest distance between two points, the total path length is always greater than or equal to the magnitude of displacement (Distance ≥ |Displacement|). They are equal only when motion occurs in a single straight line without reversing direction.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q04",
        prompt = "4. Which of the following statements is correct about a uniformly accelerated motion?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The velocity is constant.",
            "The acceleration is constant.",
            "The speed is constant but the direction is changing.",
            "The displacement increases at a uniform rate.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Kinematics",
        explanation = "Uniformly accelerated motion is defined as motion in which the acceleration remains constant in both magnitude and direction over time. Because acceleration is constant and non-zero, velocity changes at a constant rate rather than remaining constant.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q05",
        prompt = "5. Two displacement vectors have magnitudes 4 m and 3 m. Which one of the following is NOT the possible value of the magnitude of their resultant vector?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "1 m",
            "7 m",
            "5 m",
            "12 m",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vector Addition",
        explanation = "For two vectors of magnitudes A = 4 m and B = 3 m, the magnitude of their resultant vector R must lie within the range:\n|A − B| ≤ R ≤ A + B\n|4 − 3| ≤ R ≤ 4 + 3 ⇒ 1 m ≤ R ≤ 7 m.\nSince 12 m is greater than the maximum possible resultant of 7 m (which occurs when the vectors are parallel), 12 m is not possible.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q06",
        prompt = "6. A train is moving along a straight line with a constant acceleration of 5 m/s² when it passes by a traffic light point. From there on, if the time taken by the train to reach a velocity of 30 m/s is 4 seconds, then what is the distance of the train from the traffic point after 8 seconds?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "80 m",
            "160 m",
            "240 m",
            "320 m",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Uniform Acceleration",
        explanation = "Step 1: Find the initial velocity (v₀) at the traffic light point (t = 0):\nUsing v = v₀ + at with v = 30 m/s, a = 5 m/s², and t = 4 s:\n30 = v₀ + (5)(4) ⇒ 30 = v₀ + 20 ⇒ v₀ = 10 m/s.\n\nStep 2: Calculate the distance (s) traveled after t = 8 seconds:\nUsing s = v₀t + ½at²:\ns = (10)(8) + ½(5)(8²) = 80 + ½(5)(64) = 80 + 160 = 240 m.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q07",
        prompt = "7. Which one of the following statements is a necessary condition for an object to be in linear equilibrium?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The net force acting on the object is non-zero constant.",
            "The linear acceleration of the object is zero.",
            "The linear speed of the object is constant.",
            "The linear acceleration of the object is non-zero constant.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Equilibrium",
        explanation = "An object is in linear (translational) equilibrium when the vector sum of all external forces acting on it is zero (∑F = 0). By Newton's Second Law (∑F = ma), a zero net force directly requires that the linear acceleration of the object is zero (a = 0). Note that constant speed alone (Option C) is insufficient because an object moving in a circle at constant speed still has centripetal acceleration.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q08",
        prompt = "8. When an object tends to slide over the surface of another object, tiny bumps at the surface of the two objects knocking and locking together. This causes",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "gravitational force.",
            "electrostatic force.",
            "normal force.",
            "frictional force.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Friction & Forces",
        explanation = "Even seemingly smooth surfaces have microscopic irregularities (asperities or tiny bumps). When two surfaces are in contact and tend to slide past each other, these microscopic bumps interlock and resist relative motion, giving rise to frictional force.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q09",
        prompt = "9. Suppose a ball is thrown vertically upward and after reaching a maximum height, it returns back to its initial position. Which of the following statement is correct about energy changes and work done on the ball?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "On its way up, work done by gravity is positive.",
            "On its way up, change in its kinetic energy is positive.",
            "On its way down, work done by gravity is positive.",
            "On its way down, change in its potential energy is positive.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Work & Energy",
        explanation = "Work is defined as W = Fd cos(θ), where θ is the angle between force and displacement:\n• On the way up: Gravity acts downward while displacement is upward (θ = 180°), so work done by gravity is negative, and kinetic energy decreases (ΔKE < 0).\n• On the way down: Gravity acts downward and displacement is also downward (θ = 0°), so work done by gravity is positive, converting gravitational potential energy (ΔPE < 0) into kinetic energy.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q10",
        prompt = "10. The mechanical energy of an oscillating object at any point through its path is equal to",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the sum of its kinetic and potential energies.",
            "the sum of its kinetic and internal energies.",
            "the sum of its potential and internal energies.",
            "the difference between its kinetic and potential energies.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Mechanical Energy",
        explanation = "Total mechanical energy (E) of a macroscopic system is defined as the sum of its kinetic energy (K) and potential energy (U): E = K + U. In an ideal oscillating system without friction, mechanical energy remains constant as energy continuously transforms between kinetic and potential forms.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q11",
        prompt = "11. A 2 kg object accelerates with 1.5 m/s² to the right on a horizontal frictionless surface under the action of two horizontal forces, F₁ (to the right) and F₂ = 1 N (to the left). What should be the magnitude of F₁?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "2 N",
            "1 N",
            "3 N",
            "4 N",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Newton's Second Law",
        diagramId = "e2017_nat_phys_q11",
        explanation = "Taking the rightward direction as positive, apply Newton's Second Law (∑Fx = ma):\nF₁ − F₂ = ma\nSubstitute F₂ = 1 N, m = 2 kg, and a = 1.5 m/s²:\nF₁ − 1 = (2)(1.5)\nF₁ − 1 = 3 ⇒ F₁ = 3 + 1 = 4 N.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q12",
        prompt = "12. A tennis ball of mass 0.10 kg traveling horizontally at 40.0 m/s is struck back by a racket. If the ball returns back with a speed of 30.0 m/s in the opposite direction, what is the magnitude of the impulse delivered to the ball by the racket?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "3.0 kg·m/s",
            "4.0 kg·m/s",
            "7.0 kg·m/s",
            "1.0 kg·m/s",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Impulse & Momentum",
        explanation = "By the Impulse-Momentum Theorem, impulse J equals the change in momentum Δp = m(vf − vi). Let the initial direction of motion be negative (vi = −40.0 m/s) and the return direction be positive (vf = +30.0 m/s):\nJ = 0.10 kg × [30.0 m/s − (−40.0 m/s)]\nJ = 0.10 × 70.0 = 7.0 kg·m/s (or 7.0 N·s).",
    ),
    ExamQuestion(
        id = "ee2017_phys_q13",
        prompt = "13. A force that is exerted on a simple machine in order to produce input work is called",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "friction.",
            "load.",
            "effort.",
            "normal.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Simple Machines",
        explanation = "In simple machines, the external force applied by the user to operate the machine and perform input work is called the effort (Fe), while the resisting force or weight being moved by the machine is called the load (FL).",
    ),
    ExamQuestion(
        id = "ee2017_phys_q14",
        prompt = "14. Which one of the following statements is correct about transverse and longitudinal waves?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The directions of wave motion and vibration of the particles are parallel for transverse waves and perpendicular for longitudinal waves.",
            "Waves on a string are longitudinal whereas sound waves are transverse.",
            "The directions of wave motion and vibration of particles are parallel for longitudinal waves but perpendicular for transverse waves.",
            "A longitudinal wave comprises a series of crests and troughs, whereas a transverse wave comprises a series of compressions and rarefactions.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Waves",
        explanation = "In a longitudinal wave (such as sound in air), particles of the medium oscillate parallel to the direction of wave propagation, forming compressions and rarefactions. In a transverse wave (such as waves on a stretched string), particles oscillate perpendicular to the direction of wave propagation, forming crests and troughs.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q15",
        prompt = "15. An object that is partially or fully submerged in a fluid experiences an upward force from the fluid. The apparent weight of the object is the weight of the",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "fluid it displaces.",
            "object in air minus the buoyant force.",
            "object in air.",
            "fluid it displaces minus the buoyant force.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Archimedes' Principle",
        explanation = "According to Archimedes' Principle, a submerged object experiences an upward buoyant force (FB) equal to the weight of the displaced fluid. Because this buoyant force opposes gravity, the net downward force—known as the apparent weight—is given by:\nW_apparent = W_actual(in air) − FB.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q16",
        prompt = "16. A force is used to push a box of mass m along the slope of an inclined plane of angle θ with constant velocity. If the coefficient of friction between the box and the inclined plane be μ, the actual mechanical advantage (AMA) of the inclined plane is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "1 / (cos θ + μ sin θ)",
            "1 / (sin θ + μ cos θ)",
            "(cos θ + μ sin θ)",
            "(sin θ + μ cos θ)",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Inclined Plane & AMA",
        diagramId = "e2017_nat_phys_q16",
        explanation = "Actual Mechanical Advantage (AMA) is the ratio of the load force (FL = mg) to the required effort force (Fe). To push the box up the incline at constant velocity, the applied effort Fe must overcome both the parallel component of gravity (mg sin θ) and kinetic friction (fk = μN = μmg cos θ):\nFe = mg sin θ + μmg cos θ = mg(sin θ + μ cos θ).\nTherefore: AMA = FL / Fe = mg / [mg(sin θ + μ cos θ)] = 1 / (sin θ + μ cos θ).",
    ),
    ExamQuestion(
        id = "ee2017_phys_q17",
        prompt = "17. A wheel and axle of radii 40 cm and 8 cm, respectively, is used to lift a bucket of 6 kg of water from a well by applying an effort of 20 N on the wheel. The percentage efficiency of this simple machine is (take g = 10 m/s²)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "60%",
            "66.7%",
            "30%",
            "80%",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Machine Efficiency",
        explanation = "1. Velocity Ratio (VR): VR = R_wheel / r_axle = 40 cm / 8 cm = 5.\n2. Actual Mechanical Advantage (AMA): Load L = mg = 6 kg × 10 m/s² = 60 N; Effort E = 20 N. AMA = L / E = 60 N / 20 N = 3.\n3. Percentage Efficiency (η): η = (AMA / VR) × 100% = (3 / 5) × 100% = 60%.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q18",
        prompt = "18. Block A of mass m₁ = 8.0 kg travelling initially at u₁ = 6 m/s in the positive x-direction collides with block B of mass m₂ = 12 kg moving in the same direction at u₂ = 3 m/s. If the velocity of block A, immediately after the collision, is v₁ = 4 m/s to the positive x-axis, what is the velocity of the block B, immediately after the collision?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "4.33 m/s to the negative x-axis",
            "3.71 m/s to the negative x-axis",
            "3.71 m/s to the positive x-axis",
            "4.33 m/s to the positive x-axis",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Conservation of Momentum",
        explanation = "By the Law of Conservation of Linear Momentum:\nm₁u₁ + m₂u₂ = m₁v₁ + m₂v₂\n(8.0)(6) + (12)(3) = (8.0)(4) + (12)v₂\n48 + 36 = 32 + 12v₂ ⇒ 84 − 32 = 12v₂ ⇒ 52 = 12v₂\nv₂ = 52 / 12 = +4.33 m/s. Since the sign is positive, block B moves at 4.33 m/s to the positive x-axis.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q19",
        prompt = "19. The amount of heat energy required to raise the temperature of a given substance by 1 °C is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "latent heat.",
            "heat capacity.",
            "quantity of heat.",
            "specific heat capacity.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Thermal Physics",
        explanation = "Heat capacity (C) is defined as the total amount of heat energy required to raise the temperature of an entire given object or sample of a substance by 1 °C (or 1 K), given by C = Q / ΔT. By contrast, specific heat capacity (c) is the heat required per unit mass (1 kg) to raise temperature by 1 °C.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q20",
        prompt = "20. Which one of the following statements is correct about the properties of waves?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "When a wave is reflected, its speed and wavelength are changed.",
            "When a wave is refracted, its speed and wavelength remain the same.",
            "When two waves interfere destructively, the amplitude of the resultant wave is greater than the amplitude of each wave.",
            "Diffraction of a wave through a narrow gap is more observable than through a wider gap.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Wave Properties",
        explanation = "Diffraction (the bending and spreading of waves around obstacles or through openings) is most pronounced when the width of the opening (gap) is comparable to or smaller than the wavelength of the wave. Thus, diffraction through a narrow gap is much more observable than through a wider gap. (In reflection, speed and wavelength stay constant; in refraction, speed and wavelength change; in destructive interference, resultant amplitude decreases).",
    ),
    ExamQuestion(
        id = "ee2017_phys_q21",
        prompt = "21. A square metal plate of coefficient of linear expansion α, has a surface area A₀ at a temperature T₀. If the temperature is raised by an amount ΔT, then the plate surface area is changed to A which is expressed as",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "A = A₀(1 + αΔT)",
            "A = A₀(1 + 3αΔT)",
            "A = A₀(1 + 2αΔT)",
            "A = 2A₀(1 + αΔT)",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Thermal Expansion",
        explanation = "For isotropic solids, the coefficient of area (superficial) thermal expansion β is approximately twice the coefficient of linear expansion (β ≈ 2α). Therefore, the expanded surface area is:\nA = A₀(1 + βΔT) = A₀(1 + 2αΔT).",
    ),
    ExamQuestion(
        id = "ee2017_phys_q22",
        prompt = "22. The atmospheric pressure in a certain area is determined to be 103.36 kPa, using a mercury barometer. (Acceleration due to gravity, g = 10 m/s², and density of mercury, ρ_m = 13.6 × 10³ kg/m³). The height to which the mercury column rises is about",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "7.6 m",
            "760 cm",
            "76 mm",
            "76 cm",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Hydrostatic Pressure",
        diagramId = "e2017_nat_phys_q22",
        explanation = "Using the hydrostatic pressure formula P_atm = ρ_m·g·h:\nConvert P_atm = 103.36 kPa = 103,360 Pa.\nh = P_atm / (ρ_m·g) = 103,360 / (13.6 × 10³ × 10) = 103,360 / 136,000 = 0.76 m.\nConverting meters to centimeters: 0.76 m × 100 cm/m = 76 cm.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q23",
        prompt = "23. An object dropped into a sea sinks to a depth of 100 m. Which of the following is correct about the pressure the object experiences? (Assume the density of seawater is 1030 kg/m³ and the air above the sea exerts a pressure of P_atmospheric = 1.00 × 10⁵ Pa, g = 10 m/s²)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The absolute pressure exerted on it is P_absolute = 1.13 × 10⁶ Pa.",
            "The gauge pressure exerted on it is P_gauge = 1.03 × 10⁷ Pa.",
            "The gauge pressure exerted on it is P_gauge = 1.01 × 10⁵ Pa.",
            "The absolute pressure exerted on it is P_absolute = 9.30 × 10⁵ Pa.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Fluid Pressure",
        explanation = "1. Gauge Pressure (P_gauge): P_gauge = ρgh = (1030 kg/m³)(10 m/s²)(100 m) = 1,030,000 Pa = 1.03 × 10⁶ Pa.\n2. Absolute Pressure (P_absolute): P_absolute = P_atmospheric + P_gauge = (1.00 × 10⁵ Pa) + (1.03 × 10⁶ Pa) = (0.10 × 10⁶) + (1.03 × 10⁶) = 1.13 × 10⁶ Pa.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q24",
        prompt = "24. How much heat energy is required to change 5 kg of ice at −20 °C to water at 10 °C? (Specific heat capacities of water in liquid and solid phases are 4.2 kJ/kg·°C and 2.1 kJ/kg·°C respectively, and latent heat of fusion of water, L_f = 336000 J/kg).",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "2.10 × 10⁶ J",
            "1.89 × 10⁶ J",
            "4.20 × 10⁵ J",
            "1.68 × 10⁶ J",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Calorimetry & Phase Change",
        explanation = "The process occurs in three stages (with m = 5 kg):\n1. Heating ice from −20 °C to 0 °C: Q₁ = m·c_ice·ΔT₁ = (5 kg)(2100 J/kg·°C)(0 − (−20)) = 210,000 J = 0.21 × 10⁶ J.\n2. Melting ice at 0 °C into water at 0 °C: Q₂ = m·L_f = (5 kg)(336,000 J/kg) = 1,680,000 J = 1.68 × 10⁶ J.\n3. Heating liquid water from 0 °C to 10 °C: Q₃ = m·c_water·ΔT₂ = (5 kg)(4200 J/kg·°C)(10 − 0) = 210,000 J = 0.21 × 10⁶ J.\nTotal Heat Energy: Q_total = Q₁ + Q₂ + Q₃ = (0.21 + 1.68 + 0.21) × 10⁶ J = 2.10 × 10⁶ J.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q25",
        prompt = "25. An electric field is defined as a region where",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "a neutral particle experiences electric force when it is placed in that region.",
            "a charged particle experiences an electric force if it is placed in that region.",
            "a charged particle loses its charge when it is placed in that region.",
            "a charged particle experiences no electric force when it is placed in that region.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Electrostatics",
        explanation = "An electric field is a physical field surrounding electric charges that exerts an electric force (F = qE) on any other charged particle placed within that region. Neutral particles have q = 0 and experience no net electric force in a uniform electric field.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q26",
        prompt = "26. Which one of the following statements is correct about the speed of sound in different medium? The speed of sound",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "increases as the temperature and density of a material increases.",
            "in liquid is less than its speed in gas.",
            "in a colder and less dense medium is faster than in hotter and denser material.",
            "in solid is less than its speed in liquid.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Sound Waves",
        explanation = "Sound is a mechanical wave that travels fastest in solids, slower in liquids, and slowest in gases (v_solid > v_liquid > v_gas) because particles in denser, stiffer solids are tightly coupled and transmit vibrations rapidly. Additionally, increasing the temperature of a medium increases particle kinetic energy and collisions, further increasing the speed of sound.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q27",
        prompt = "27. Four resistors are connected to a voltage source V: R₁ and R₂ are along the top main branch leading from the battery to a junction where the circuit splits into two parallel branches containing R₃ and R₄ which then rejoin and return to the negative terminal. Which one of the following is correct about the circuit?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "R₁ is connected in series with the effective combination of R₃ and R₄",
            "R₂ is connected in parallel with the effective combination of R₃ and R₄",
            "R₂ is connected in parallel with R₃",
            "R₁ is connected in parallel with R₂",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "DC Circuits",
        diagramId = "e2017_nat_phys_q27",
        explanation = "Tracing the current from the positive terminal of the battery: the total current passes sequentially through R₁ and then R₂ before splitting into two parallel branches containing R₃ and R₄. Therefore, R₁, R₂, and the parallel combination (R₃ ∥ R₄) all carry the exact same total circuit current and are connected in series with one another.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q28",
        prompt = "28. What is the magnitude of electric field strength at a distance of 2.0 m from a point charge, Q = 4.0 C? (k = 9.0 × 10⁹ N·m²/C²)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "54.0 × 10⁹ N/C",
            "18.0 × 10⁹ N/C",
            "9.0 × 10⁹ N/C",
            "72.0 × 10⁹ N/C",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Electric Field",
        explanation = "By Coulomb's law for electric field strength due to a point charge:\nE = k|Q| / r²\nSubstitute k = 9.0 × 10⁹ N·m²/C², Q = 4.0 C, and r = 2.0 m:\nE = (9.0 × 10⁹ × 4.0) / (2.0)² = (36.0 × 10⁹) / 4.0 = 9.0 × 10⁹ N/C.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q29",
        prompt = "29. A wire that has a resistance of 6 Ω is drawn out so as to make it into a new wire two times as long as the original and half cross-sectional area of the original. What will be the resistance of the new wire?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "3 Ω",
            "24 Ω",
            "12 Ω",
            "6 Ω",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Electrical Resistance",
        explanation = "Electrical resistance is given by R = ρ(L/A), where ρ is resistivity, L is length, and A is cross-sectional area. For the new wire, L_new = 2L and A_new = A/2:\nR_new = ρ(2L / (A/2)) = 4 × [ρ(L/A)] = 4R_original.\nGiven R_original = 6 Ω: R_new = 4 × 6 Ω = 24 Ω.",
    ),
    ExamQuestion(
        id = "ee2017_phys_q30",
        prompt = "30. A long straight wire carries a current of 5.0 A. What is the magnetic field strength produced by the current at a distance of 2.0 cm from the wire? (Magnetic permeability of free space μ₀ = 4π × 10⁻⁷ T·m/A)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "20 × 10⁻⁵ T",
            "5 × 10⁻⁵ T",
            "5π × 10⁻⁵ T",
            "20π × 10⁻⁵ T",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Electromagnetism",
        explanation = "The magnetic field strength at a perpendicular distance r from a long straight current-carrying wire is given by Ampere's Law:\nB = (μ₀I) / (2πr)\nConvert distance to meters: r = 2.0 cm = 0.02 m = 2.0 × 10⁻² m.\nB = (4π × 10⁻⁷ × 5.0) / (2π × 2.0 × 10⁻²)\nCancel 2π from numerator and denominator:\nB = (2 × 10⁻⁷ × 5.0) / (2.0 × 10⁻²) = 10 × 10⁻⁷ / (2.0 × 10⁻²) = 5 × 10⁻⁵ T.",
    ),
)
