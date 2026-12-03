/**
 * Control input and networking for piloted MCHeli vehicles.
 *
 * <p>This package owns the seam between a rider's key and mouse input and the platform-agnostic flight sim
 * ({@link mcheli.agnostic.sim}). The flow mirrors the original mod's {@code MCH_PacketPlayerControlBase}: the client
 * captures the held keys and mouse motion ({@code mcheli.dependent.client.MchClientInput}) and sends them as a
 * {@link mcheli.dependent.control.ServerboundControlPayload}; the server handler writes them into the addressed
 * vehicle's {@link mcheli.dependent.control.MchControlState}; and each server tick the vehicle calls
 * {@link mcheli.dependent.control.MchControlState#snapshot(float)} to mint the immutable
 * {@link mcheli.agnostic.sim.ControlInput} that {@link mcheli.agnostic.sim.AircraftFlightController#tickServer}
 * consumes.
 *
 * <p>The other {@code Serverbound*Payload}s carry discrete actions (rotation, weapon and seat switching, gunner mode,
 * blade folding, flares, VTOL, the vehicle GUI, lock notifications); {@link mcheli.dependent.control.ClientboundRwrPayload}
 * is the radar-warning tone. {@link mcheli.dependent.control.MchControlNetwork} registers every payload type and the
 * server receivers.
 *
 * <p>{@code MchControlState} holds no Minecraft networking type, so tests and self-tests can drive a vehicle by
 * setting its fields directly.
 */
package mcheli.dependent.control;
