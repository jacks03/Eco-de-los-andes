
package com.ecos.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;

import java.util.EnumSet;

public class CondorFlightGoal extends Goal {

    private final PathfinderMob condor;
    private int flightTicks;

    public CondorFlightGoal(PathfinderMob condor) {
        this.condor = condor;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        return condor.onGround()
                && condor.getTarget() == null
                && condor.getRandom().nextInt(300) == 0;
    }

    @Override
    public boolean canContinueToUse() {
        return flightTicks < 160
                && !condor.getNavigation().isDone()
                && condor.getTarget() == null;
    }

    @Override
    public void start() {
        flightTicks = 0;

        BlockPos origin = condor.blockPosition();

        int x = condor.getRandom().nextInt(17) - 8;
        int z = condor.getRandom().nextInt(17) - 8;
        int y = 4 + condor.getRandom().nextInt(5);

        BlockPos destination = origin.offset(x, y, z);

        condor.setNoGravity(true);

        condor.getNavigation().moveTo(
                destination.getX() + 0.5,
                destination.getY() + 0.5,
                destination.getZ() + 0.5,
                1.0
        );
    }

    @Override
    public void tick() {
        flightTicks++;
    }

    @Override
    public void stop() {
        condor.getNavigation().stop();
        condor.setNoGravity(false);
    }
}
