package com.nicoletfear.robot;

import com.nicoletfear.lib.system.Component;

/** Constructs and wires together the robot's subsystems and translates driver input into superstructure states. */
public final class RobotContainer extends Component {

    /** Applies deadbands to the driver controller. */
    public RobotContainer() {
        super("Robot Container");
    }
}
