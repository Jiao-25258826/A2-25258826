/**
 * A show attraction, such as a live stage performance.
 *
 * <p>A show extends {@link Site} but does <em>not</em> implement
 * {@link InspectableItem}: performers on a stage need no technical safety
 * inspection. Unlike a ride, a show runs whether or not anyone is waiting - a
 * performance goes ahead even to an empty house, and an empty performance
 * still counts as one cycle.</p>
 */
public class StageShow extends Site {

    /** Theme of the show, for example "Illusion" or "Circus". */
    private final String theme;

    /**
     * Creates a show with its core details and theme.
     *
     * @param id               numeric-only identifier
     * @param name             display name
     * @param capacityPerCycle maximum audience per performance
     * @param theme            show theme; must not be blank
     */
    public StageShow(String id, String name, int capacityPerCycle, String theme) {
        super(id, name, capacityPerCycle);
        if (theme == null || theme.trim().isEmpty()) {
            throw new IllegalArgumentException("StageShow theme must not be blank.");
        }
        this.theme = theme.trim();
    }

    /**
     * {@inheritDoc}
     *
     * @return {@code true}: a show runs even to an empty house
     */
    @Override
    protected boolean runsToEmptyHouse() {
        return true;
    }

    /**
     * {@inheritDoc}
     *
     * @return the label "Show"
     */
    @Override
    public String getKind() {
        return "Show";
    }

    /**
     * Returns the show theme.
     *
     * @return theme
     */
    public String getTheme() {
        return theme;
    }

    /**
     * {@inheritDoc}
     *
     * @return show details plus theme
     */
    @Override
    public String toString() {
        return commonDetails() + " | Theme: " + theme;
    }
}


