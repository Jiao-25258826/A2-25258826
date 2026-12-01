import java.util.Comparator;

/**
 * Orders visitors first by name, then by membership level for visitors who share
 * the same name.
 *
 * <p>This second ordering is fully independent of age, so it cannot rely on
 * the {@link Comparable} ordering built into {@link Guest}. A dedicated
 * {@link Comparator} supplies this alternative ordering instead.</p>
 */
public class NameThenMembershipComparator implements Comparator<Guest> {

    /**
     * Compares two visitors by name, breaking ties with membership level.
     *
     * @param first  first visitor
     * @param second second visitor
     * @return negative, zero or positive according to the name then membership level order
     */
    @Override
    public int compare(Guest first, Guest second) {
        int byName = first.getName().compareToIgnoreCase(second.getName());
        if (byName != 0) {
            return byName;
        }
        return first.getMembershipLevel().compareTo(second.getMembershipLevel());
    }
}


