package es.thefactory.hellospringdatajpa.dal.entity;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.With;

import java.util.UUID;

/**
 * @author Pablo Lorenzo Manzano.
 */
@With
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class TeamEntityBuilder {

    /**
     *
     */
    private UUID teamId = null;

    /**
     *
     */
    private String name = "Equipo 1";

    /**
     *
     * @return TeamEntityBuilder
     */
    public static TeamEntityBuilder aTeamEntity() {
        return (new TeamEntityBuilder());
    }

    /**
     *
     * @return TeamEntity
     */
    public TeamEntity build() {
        TeamEntity teamEntity = new TeamEntity();
        teamEntity.setTeamId(teamId);
        teamEntity.setName(name);

        return teamEntity;
    }
}
