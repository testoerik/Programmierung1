
public record GlobalPosition(double latitude, double longitude) {

	// compact constructor.
	public GlobalPosition {
		/// check if latitude or longitude are less than -90.0 or greater than 90.0.
		if ((latitude < -90.0 || latitude > 90.0) || (longitude < -180.0 || longitude > 180.0)) {
			latitude = 0;
			longitude = 0;
		}
	}

	/// check if the current coordinates are more north than the other coordinates.
	public boolean isNorthOf(GlobalPosition other) {
		return this.latitude > other.latitude;
	}

	/**
	 * does the same than the isNorthOf() method. The implementation is a little bit
	 * trickier because we have two exceptions.
	 */
	public boolean isEastOf(GlobalPosition other) {
		if (this.longitude > other.longitude) {
			/// first exception
			if ((this.longitude == 180.0 && other.longitude == -180.0)
					|| (this.longitude == -180.0 && other.longitude == 180.0)) {
				return false;
			} else if ((this.latitude == 90 || this.latitude == -90)
					|| (other.latitude == 90 || other.latitude == -90)) {
				return false;
			} else {
				return true;
			}
		} else {
			return false;
		}
	}

	/**
	 * returns true, if and only if both object represent the same point on earth.
	 * in order to do that, we use the isNorthOf() and isEastOf() methods.
	 */
	 @Override
	 public boolean equals(Object other) {
		if (other instanceof GlobalPosition otherPos) {
			if ((this.isNorthOf(otherPos) || otherPos.isNorthOf(this)) && ((this.isNorthOf(otherPos) || otherPos.isNorthOf(otherPos)))) {
				return false;
			}
			return true;
		}
		return false;
	}
}
