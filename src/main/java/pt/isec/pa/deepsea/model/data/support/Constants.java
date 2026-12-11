package pt.isec.pa.deepsea.model.data.support;

public class Constants {



    //  Impede instanciação - Prevent instantiation
    private Constants() {}


    // DEFENSE MODE ---------------------------------------------------------------


    // If true, the game runs in defense/demo mode
    public static final boolean DEFENSE_MODE = false;



    // SURFACE GRID (Phase A) ---------------------------------------------------------------

    // Number of rows in the surface grid (n2).
    public static final int SURFACE_ROWS = 15;

    // Number of columns in the surface grid (m2).
    public static final int SURFACE_COLS = 30;




    // MARINE TRENCH / DESCENT-ASCENT GRID (Phase B) ----------------------------

    // Number of rows in the marine trench grid (n3) — represents depth.
    public static final int TRENCH_ROWS = 20;

    // Number of columns in the marine trench grid (m3) — represents width of the trench.
    public static final int TRENCH_COLS = 10;

    // Maximum number of obstacles (sea animals + currents) per trench dive (n4).
    public static final int MAX_TRENCH_OBSTACLES = 6;




    // SEABED GRID (Phase C) ------------------------------------------------------


    // Number of rows in the seabed exploration grid (n5).
    public static final int SEABED_ROWS = 10;

    // Number of columns in the seabed exploration grid (m5).
    public static final int SEABED_COLS = 10;

    // Maximum number of monsters per seabed grid (n7).
    public static final int MAX_SEABED_MONSTERS = 5;


    // GAME / ARTIFACTS ----------------------------------------------------------------


    // Total number of artifacts to collect to win the game (n1).
    public static final int TOTAL_ARTIFACTS = 5;

    // Number of drones available at the start of the game.
    public static final int INITIAL_DRONES = 3;

    // Starting obstacle ID counter for sea animals, currents and monsters.
    public static final int OBSTACLE_ID_START = 1001;

    // Starting artifact ID counter
    public static final int ARTIFACT_ID_START = 1;

    // SHIP — FUEL -----------------------------------------------------------------------------


    // Initial fuel level of the ship (percentage 0–100).
    public static final int SHIP_INITIAL_FUEL = 100;

    // Fuel consumed by the ship per movement on the surface grid.
    public static final int SHIP_MOVE_FUEL_COST = 1;


    // DRONE — FUEL ------------------------------------------------------------------------


    // Maximum fuel capacity of the drone tank (percentage 0–100).
    public static final int DRONE_MAX_FUEL = 100;

    // Initial fuel level of the drone when deployed.
    public static final int DRONE_INITIAL_FUEL = 100;

    // Fuel consumed by the drone per movement during descent/ascent.
    public static final int DRONE_MOVE_FUEL_COST = 1;

    // Fuel consumed by the drone per movement on the seabed.
    public static final int DRONE_SEABED_MOVE_FUEL_COST = 1;

    // Fuel consumed by the drone per movement when passing through a sea current (double normal cost).
    public static final int DRONE_CURRENT_FUEL_COST = DRONE_MOVE_FUEL_COST * 2;

    // Extra fuel consumed when collecting an ore on the seabed (percentage).
    public static final int DRONE_ORE_COLLECT_FUEL_COST = 1;


    // DRONE — HULL INTEGRITY --------------------------------------------------------------------


    /** Maximum hull integrity value of the drone. */
    public static final int DRONE_MAX_INTEGRITY = 100;

    /** Initial hull integrity of the drone when first deployed. */
    public static final int DRONE_INITIAL_INTEGRITY = 100;

    /**
     * Hull integrity damage caused by a monster encounter on the seabed (percentage).
     * Damage during descent/ascent follows the prime number sequence instead.
     */
    public static final double DRONE_MONSTER_DAMAGE = 5.0;



    // PUZZLE (Phase D — Mini-game) ---------------------------------------------------------------

    // Maximum number of moves allowed to solve the 4x4 sliding puzzle (n6).
    public static final int PUZZLE_MAX_MOVES = 100;

    // Number of rows in the puzzle grid (always 4).
    public static final int PUZZLE_ROWS = 4;

    // Number of columns in the puzzle grid (always 4).
    public static final int PUZZLE_COLS = 4;

    // Total number of pieces in the puzzle (rows * cols - 1 empty space).
    public static final int PUZZLE_PIECES = PUZZLE_ROWS * PUZZLE_COLS - 1;



    // SEABED CONSTANTS -------------------------------------------------------------------------

    public static final int NUM_ORES_PER_SEABED = 3;
    public static final int NUM_ARTIFACTS_PER_SEABED = 1;
    public static final int MAX_ORE_AMOUNT = 5;


    public static final int REPAIR_FUEL_COST = 5;
    public static final int REPAIR_INTEGRITY_RESTORE = 20;
    public static final int UPGRADE_MINERAL_COST = 3;
    public static final int UPGRADE_FUEL_BONUS = 10;


    public static final String LOG_FILE_NAME = "log_file_deepsea.txt";



    //DEEP SEA MANAGER ----------------------
    public static final String PROP_STATE = "state";
    public static final String PROP_DATA  = "data";
    public static final String PROP_LOG   = "log";

}
