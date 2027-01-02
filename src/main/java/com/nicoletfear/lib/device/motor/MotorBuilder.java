
package com.nicoletfear.lib.device.motor;

import static com.nicoletfear.lib.units.AngleUnit.Degrees;
import static com.nicoletfear.lib.units.AngularAccelerationUnit.RotationsPerSecondSquared;
import static com.nicoletfear.lib.units.AngularVelocityUnit.RotationsPerSecond;
import static com.nicoletfear.lib.units.CurrentUnit.Amps;

import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.ctre.phoenix6.configs.FeedbackConfigs;
import com.ctre.phoenix6.configs.MotionMagicConfigs;
import com.ctre.phoenix6.configs.MotorOutputConfigs;
import com.ctre.phoenix6.configs.SoftwareLimitSwitchConfigs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.FeedbackSensorSourceValue;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.nicoletfear.lib.CanId;
import com.nicoletfear.lib.simulation.SimulationManager;
import com.nicoletfear.lib.units.Angle;
import com.nicoletfear.lib.units.Current;
import org.jspecify.annotations.Nullable;
import org.wpilib.framework.RobotBase;

/**
 * Stores the configuration parameters used to construct and configure a motor.
 *
 * <p>Provides immutable methods for modifying individual configuration values and creating a CTRE Phoenix 6
 * {@link TalonFXConfiguration}.
 *
 * @param id CAN ID and bus of the motor
 * @param simulationManager simulation manager used by the motor
 * @param sensorToMechanismRatio ratio of sensor rotations to mechanism rotations
 * @param rotorToSensorRatio ratio of rotor rotations to sensor rotations
 * @param radianToMeterRatio ratio of mechanism radians to meters of linear movement
 * @param neutralMode motor behavior when no output is applied
 * @param feedforwardValues PID and feedforward gains
 * @param statorCurrentLimit maximum stator current
 * @param supplyCurrentLimit maximum supply current
 * @param softForwardLimit optional forward software limit
 * @param softReverseLimit optional reverse software limit
 * @param inverted motor inversion setting
 * @param alignment optional follower motor alignment
 * @param remoteCanCoderId optional remote CANcoder ID used for feedback
 */
public record MotorBuilder(
        CanId id,
        SimulationManager simulationManager,
        double sensorToMechanismRatio,
        double rotorToSensorRatio,
        double radianToMeterRatio,
        NeutralModeValue neutralMode,
        FeedforwardValues feedforwardValues,
        Current statorCurrentLimit,
        Current supplyCurrentLimit,
        @Nullable Angle softForwardLimit,
        @Nullable Angle softReverseLimit,
        InvertedValue inverted,
        @Nullable MotorAlignmentValue alignment,
        @Nullable CanId remoteCanCoderId) {

    /**
     * Creates a motor configuration with default settings.
     *
     * <p>Ratios default to 1.0, neutral mode defaults to brake, current limits default to 120 A and 70 A,
     * and optional settings default to null.
     *
     * @param id CAN ID and bus of the motor
     * @param simulationManager simulation manager used by the motor
     * @param feedforwardValues PID and feedforward gains
     */
    public MotorBuilder(CanId id, SimulationManager simulationManager, FeedforwardValues feedforwardValues) {
        this(
                id,
                simulationManager,
                1.0,
                1.0,
                1.0,
                NeutralModeValue.Brake,
                feedforwardValues,
                Amps.of(120),
                Amps.of(70),
                null,
                null,
                InvertedValue.CounterClockwise_Positive,
                null,
                null);
    }

    /**
     * Creates a copy of this configuration with a different CAN ID.
     *
     * @param id new CAN ID and bus
     * @return a new {@code MotorBuilder} with the updated ID
     */
    public MotorBuilder withId(CanId id) {
        return new MotorBuilder(
                id,
                simulationManager,
                sensorToMechanismRatio,
                rotorToSensorRatio,
                radianToMeterRatio,
                neutralMode,
                feedforwardValues,
                statorCurrentLimit,
                supplyCurrentLimit,
                softForwardLimit,
                softReverseLimit,
                inverted,
                alignment,
                remoteCanCoderId);
    }

    /**
     * Creates a copy of this configuration with a different simulation manager.
     *
     * @param simulationManager new simulation manager
     * @return a new {@code MotorBuilder} with the updated simulation manager
     */
    public MotorBuilder withSimulationManager(SimulationManager simulationManager) {
        return new MotorBuilder(
                id,
                simulationManager,
                sensorToMechanismRatio,
                rotorToSensorRatio,
                radianToMeterRatio,
                neutralMode,
                feedforwardValues,
                statorCurrentLimit,
                supplyCurrentLimit,
                softForwardLimit,
                softReverseLimit,
                inverted,
                alignment,
                remoteCanCoderId);
    }

    /**
     * Creates a copy of this configuration with a different sensor-to-mechanism ratio.
     *
     * @param sensorToMechanismRatio new sensor-to-mechanism ratio
     * @return a new {@code MotorBuilder} with the updated ratio
     */
    public MotorBuilder withSensorToMechanismRatio(double sensorToMechanismRatio) {
        return new MotorBuilder(
                id,
                simulationManager,
                sensorToMechanismRatio,
                rotorToSensorRatio,
                radianToMeterRatio,
                neutralMode,
                feedforwardValues,
                statorCurrentLimit,
                supplyCurrentLimit,
                softForwardLimit,
                softReverseLimit,
                inverted,
                alignment,
                remoteCanCoderId);
    }

    /**
     * Creates a copy of this configuration with a different rotor-to-sensor ratio.
     *
     * @param rotorToSensorRatio new rotor-to-sensor ratio
     * @return a new {@code MotorBuilder} with the updated ratio
     */
    public MotorBuilder withRotorToSensorRatio(double rotorToSensorRatio) {
        return new MotorBuilder(
                id,
                simulationManager,
                sensorToMechanismRatio,
                rotorToSensorRatio,
                radianToMeterRatio,
                neutralMode,
                feedforwardValues,
                statorCurrentLimit,
                supplyCurrentLimit,
                softForwardLimit,
                softReverseLimit,
                inverted,
                alignment,
                remoteCanCoderId);
    }

    /**
     * Creates a copy of this configuration with a different radian-to-meter ratio.
     *
     * @param radianToMeterRatio new radian-to-meter ratio
     * @return a new {@code MotorBuilder} with the updated ratio
     */
    public MotorBuilder withRadianToMeterRatio(double radianToMeterRatio) {
        return new MotorBuilder(
                id,
                simulationManager,
                sensorToMechanismRatio,
                rotorToSensorRatio,
                radianToMeterRatio,
                neutralMode,
                feedforwardValues,
                statorCurrentLimit,
                supplyCurrentLimit,
                softForwardLimit,
                softReverseLimit,
                inverted,
                alignment,
                remoteCanCoderId);
    }

    /**
     * Creates a copy of this configuration with a different neutral mode.
     *
     * @param neutralMode new neutral mode
     * @return a new {@code MotorBuilder} with the updated neutral mode
     */
    public MotorBuilder withNeutralMode(NeutralModeValue neutralMode) {
        return new MotorBuilder(
                id,
                simulationManager,
                sensorToMechanismRatio,
                rotorToSensorRatio,
                radianToMeterRatio,
                neutralMode,
                feedforwardValues,
                statorCurrentLimit,
                supplyCurrentLimit,
                softForwardLimit,
                softReverseLimit,
                inverted,
                alignment,
                remoteCanCoderId);
    }

    /**
     * Creates a copy of this configuration with different PID and feedforward gains.
     *
     * @param feedforwardValues new PID and feedforward gains
     * @return a new {@code MotorBuilder} with the updated gains
     */
    public MotorBuilder withFeedforwardValues(FeedforwardValues feedforwardValues) {
        return new MotorBuilder(
                id,
                simulationManager,
                sensorToMechanismRatio,
                rotorToSensorRatio,
                radianToMeterRatio,
                neutralMode,
                feedforwardValues,
                statorCurrentLimit,
                supplyCurrentLimit,
                softForwardLimit,
                softReverseLimit,
                inverted,
                alignment,
                remoteCanCoderId);
    }

    /**
     * Creates a copy of this configuration with a different stator current limit.
     *
     * @param statorCurrentLimit new stator current limit
     * @return a new {@code MotorBuilder} with the updated current limit
     */
    public MotorBuilder withStatorCurrentLimit(Current statorCurrentLimit) {
        return new MotorBuilder(
                id,
                simulationManager,
                sensorToMechanismRatio,
                rotorToSensorRatio,
                radianToMeterRatio,
                neutralMode,
                feedforwardValues,
                statorCurrentLimit,
                supplyCurrentLimit,
                softForwardLimit,
                softReverseLimit,
                inverted,
                alignment,
                remoteCanCoderId);
    }

    /**
     * Creates a copy of this configuration with a different supply current limit.
     *
     * @param supplyCurrentLimit new supply current limit
     * @return a new {@code MotorBuilder} with the updated current limit
     */
    public MotorBuilder withSupplyCurrentLimit(Current supplyCurrentLimit) {
        return new MotorBuilder(
                id,
                simulationManager,
                sensorToMechanismRatio,
                rotorToSensorRatio,
                radianToMeterRatio,
                neutralMode,
                feedforwardValues,
                statorCurrentLimit,
                supplyCurrentLimit,
                softForwardLimit,
                softReverseLimit,
                inverted,
                alignment,
                remoteCanCoderId);
    }

    /**
     * Creates a copy of this configuration with a different forward software limit.
     *
     * @param softForwardLimit new forward software limit
     * @return a new {@code MotorBuilder} with the updated limit
     */
    public MotorBuilder withSoftForwardLimit(Angle softForwardLimit) {
        return new MotorBuilder(
                id,
                simulationManager,
                sensorToMechanismRatio,
                rotorToSensorRatio,
                radianToMeterRatio,
                neutralMode,
                feedforwardValues,
                statorCurrentLimit,
                supplyCurrentLimit,
                softForwardLimit,
                softReverseLimit,
                inverted,
                alignment,
                remoteCanCoderId);
    }

    /**
     * Creates a copy of this configuration without a forward software limit.
     *
     * @return a new {@code MotorBuilder} with the forward software limit removed
     */
    public MotorBuilder withoutSoftForwardLimit() {
        return new MotorBuilder(
                id,
                simulationManager,
                sensorToMechanismRatio,
                rotorToSensorRatio,
                radianToMeterRatio,
                neutralMode,
                feedforwardValues,
                statorCurrentLimit,
                supplyCurrentLimit,
                null,
                softReverseLimit,
                inverted,
                alignment,
                remoteCanCoderId);
    }

    /**
     * Creates a copy of this configuration with a different reverse software limit.
     *
     * @param softReverseLimit new reverse software limit
     * @return a new {@code MotorBuilder} with the updated limit
     */
    public MotorBuilder withSoftReverseLimit(Angle softReverseLimit) {
        return new MotorBuilder(
                id,
                simulationManager,
                sensorToMechanismRatio,
                rotorToSensorRatio,
                radianToMeterRatio,
                neutralMode,
                feedforwardValues,
                statorCurrentLimit,
                supplyCurrentLimit,
                softForwardLimit,
                softReverseLimit,
                inverted,
                alignment,
                remoteCanCoderId);
    }

    /**
     * Creates a copy of this configuration without a reverse software limit.
     *
     * @return a new {@code MotorBuilder} with the reverse software limit removed
     */
    public MotorBuilder withoutSoftReverseLimit() {
        return new MotorBuilder(
                id,
                simulationManager,
                sensorToMechanismRatio,
                rotorToSensorRatio,
                radianToMeterRatio,
                neutralMode,
                feedforwardValues,
                statorCurrentLimit,
                supplyCurrentLimit,
                softForwardLimit,
                null,
                inverted,
                alignment,
                remoteCanCoderId);
    }

    /**
     * Creates a copy of this configuration with a different inversion setting.
     *
     * @param inverted new motor inversion setting
     * @return a new {@code MotorBuilder} with the updated inversion setting
     */
    public MotorBuilder withInverted(InvertedValue inverted) {
        return new MotorBuilder(
                id,
                simulationManager,
                sensorToMechanismRatio,
                rotorToSensorRatio,
                radianToMeterRatio,
                neutralMode,
                feedforwardValues,
                statorCurrentLimit,
                supplyCurrentLimit,
                softForwardLimit,
                softReverseLimit,
                inverted,
                alignment,
                remoteCanCoderId);
    }

    /**
     * Creates a copy of this configuration with a different follower alignment.
     *
     * @param alignment new follower alignment
     * @return a new {@code MotorBuilder} with the updated alignment
     */
    public MotorBuilder withAlignment(MotorAlignmentValue alignment) {
        return new MotorBuilder(
                id,
                simulationManager,
                sensorToMechanismRatio,
                rotorToSensorRatio,
                radianToMeterRatio,
                neutralMode,
                feedforwardValues,
                statorCurrentLimit,
                supplyCurrentLimit,
                softForwardLimit,
                softReverseLimit,
                inverted,
                alignment,
                remoteCanCoderId);
    }

    /**
     * Creates a copy of this configuration without a follower alignment.
     *
     * @return a new {@code MotorBuilder} with the alignment removed
     */
    public MotorBuilder withoutAlignment() {
        return new MotorBuilder(
                id,
                simulationManager,
                sensorToMechanismRatio,
                rotorToSensorRatio,
                radianToMeterRatio,
                neutralMode,
                feedforwardValues,
                statorCurrentLimit,
                supplyCurrentLimit,
                softForwardLimit,
                softReverseLimit,
                inverted,
                null,
                remoteCanCoderId);
    }

    /**
     * Creates a copy of this configuration with a different remote CANcoder ID.
     *
     * @param remoteCanCoderId new remote CANcoder ID
     * @return a new {@code MotorBuilder} with the updated ID
     */
    public MotorBuilder withRemoteCanCoderId(CanId remoteCanCoderId) {
        return new MotorBuilder(
                id,
                simulationManager,
                sensorToMechanismRatio,
                rotorToSensorRatio,
                radianToMeterRatio,
                neutralMode,
                feedforwardValues,
                statorCurrentLimit,
                supplyCurrentLimit,
                softForwardLimit,
                softReverseLimit,
                inverted,
                alignment,
                remoteCanCoderId);
    }

    /**
     * Creates a copy of this configuration without a remote CANcoder ID.
     *
     * @return a new {@code MotorBuilder} with the remote CANcoder ID removed
     */
    public MotorBuilder withoutRemoteCanCoderId() {
        return new MotorBuilder(
                id,
                simulationManager,
                sensorToMechanismRatio,
                rotorToSensorRatio,
                radianToMeterRatio,
                neutralMode,
                feedforwardValues,
                statorCurrentLimit,
                supplyCurrentLimit,
                softForwardLimit,
                softReverseLimit,
                inverted,
                alignment,
                null);
    }

    /**
     * Creates a CTRE Phoenix 6 configuration from the stored motor settings.
     *
     * <p>Configures feedback ratios, neutral mode, inversion, Slot 0 gains, current limits, and Motion Magic
     * cruise velocity and acceleration. Motion Magic values are fixed at 100 rotations per second and
     * 100 rotations per second squared.
     *
     * <p>Software limits and remote CANcoder feedback are configured when their corresponding values are provided.
     *
     * @return a configured {@link TalonFXConfiguration}
     */
    public TalonFXConfiguration getTalonFXConfiguration() {
        TalonFXConfiguration result = new TalonFXConfiguration()
                .withFeedback(new FeedbackConfigs()
                        .withSensorToMechanismRatio(sensorToMechanismRatio)
                        .withRotorToSensorRatio(rotorToSensorRatio))
                .withMotorOutput(new MotorOutputConfigs().withNeutralMode(neutralMode))
                .withSlot0(feedforwardValues.getSlot0Configs())
                .withMotionMagic(new MotionMagicConfigs()
                        .withMotionMagicAcceleration(RotationsPerSecondSquared.raw(100.0))
                        .withMotionMagicCruiseVelocity(RotationsPerSecond.raw(100.0)))
                .withCurrentLimits(new CurrentLimitsConfigs()
                        .withStatorCurrentLimitEnable(true)
                        .withSupplyCurrentLimitEnable(true)
                        .withStatorCurrentLimit(statorCurrentLimit.in(Amps))
                        .withSupplyCurrentLimit(supplyCurrentLimit.in(Amps)))
                .withMotorOutput(new MotorOutputConfigs().withInverted(inverted));

        if (softForwardLimit != null) {
            result.SoftwareLimitSwitch = new SoftwareLimitSwitchConfigs()
                    .withForwardSoftLimitEnable(true)
                    .withForwardSoftLimitThreshold(softForwardLimit.in(Degrees));
        }

        if (softReverseLimit != null) {
            result.SoftwareLimitSwitch = new SoftwareLimitSwitchConfigs()
                    .withReverseSoftLimitEnable(true)
                    .withReverseSoftLimitThreshold(softReverseLimit.in(Degrees));
        }

        if (softForwardLimit != null && softReverseLimit != null) {
            result.SoftwareLimitSwitch = new SoftwareLimitSwitchConfigs()
                    .withForwardSoftLimitEnable(true)
                    .withReverseSoftLimitEnable(true)
                    .withForwardSoftLimitThreshold(softForwardLimit.in(Degrees))
                    .withReverseSoftLimitThreshold(softReverseLimit.in(Degrees));
        }

        if (remoteCanCoderId != null) {
            result.Feedback.FeedbackRemoteSensorID = remoteCanCoderId.id();
            result.Feedback.FeedbackSensorSource = FeedbackSensorSourceValue.RemoteCANcoder;
        }

        return result;
    }

    /**
     * Constructs a motor implementation for the current runtime environment.
     *
     * <p>Creates a {@link TalonFxMotor} on real hardware or a {@link SimTalonFxMotor} in simulation.
     *
     * @return a real or simulated motor implementation
     */
    public Motor build() {
        return RobotBase.isReal() ? new TalonFxMotor(this) : new SimTalonFxMotor(this);
    }
}
