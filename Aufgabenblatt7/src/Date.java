/*
 * @author: Erik Hagmüller
 */
/**this class models a valid date with the format dd.mm.yyyy*/
public class Date {

	private int day;
	private int month;
	private int year;

	// Default-Konstruktor
	public Date() {
		this.day = 1;
		this.month = 1;
		this.year = 2024;
	}

	public Date(int day, int month, int year) {
		if (isValidDate(day, month, year)) {
			this.day = day;

			this.month = month;

			this.year = year;
		} else {
			this.day = 1;
			this.month = 1;
			this.year = 2024;
		}
	}

	// copy-constructor
	public Date(Date other) {

		this.day = other.day;

		this.month = other.month;

		this.year = other.year;
	}

	// method isLeapYear(year) which checks, if the given year is a leap year or
	// not.
	public boolean isLeapYear(int year) {
		if ((year % 4) == 0) {
			if ((year % 100) == 0) {
				if ((year % 400) == 0) {
					return true;
				} else {
					return false;
				}
			} else {
				return true;
			}
		} else {
			return false;
		}
	}

	// method isValidDay(), which checks, if the given date is correct.
	public boolean isValidDate(int day, int month, int year) {
		// first, we check whether the given year is a positive number or not. If it is
		// not a positive number, we return false.
		if (year <= 0) {
			return false;
		} else {
			// in order to check if the day is correct, we use switch-case.
			switch (month) {
			case 2:
				if (isLeapYear(year)) {
					return ((day >= 1) && (day <= 29));
				} else {
					return ((day >= 1) && (day <= 28));
				}
			case 1, 3, 5, 7, 8, 10, 12:
				return ((day >= 1) && (day <= 31));
			case 4, 6, 9, 11:
				return ((day >= 1) && (day <= 30));
			}
			return false;
		}
	}

	// getter methods getDay(), getMonth(), getYear():

	// getDay()
	public int getDay() {
		return this.day;
	}

	// getMonth()
	public int getMonth() {
		return this.month;
	}

	// getYear()
	public int getYear() {
		return this.year;
	}

	// dayString() which returns the day (integer) in String format "dd.".
	public String dayString(int day) {
		if (day < 10) {
			return "0" + day + ".";
		} else {
			return "" + day + ".";
		}
	}

	// monthString() which returns the month (integer) in String format ".mm"
	public String monthString(int month) {
		if (month < 10) {
			return "0" + month + ".";
		} else {
			return "" + month + ".";
		}
	}

	// yearString() which return the year (integer) in String format ".yyyy"
	public String yearString(int year) {
		if (year < 1000) {
			if (year < 100) {
				if (year < 10) {
					return "000" + year;
				} else {
					return "00" + year;
				}
			} else {
				return "0" + year;
			}
		} else {
			return "" + year;
		}
	}

	// toString() method, which return the date object as String "dd.mm.yy"
	public String toString() {
		return dayString(this.day) + monthString(this.month) + yearString(this.year);
	}

	public boolean setDate(int newDay, int newMonth, int newYear) {
		if (isValidDate(newDay, newMonth, newYear)) {
			this.day = newDay;
			this.month = newMonth;
			this.year = newYear;
			return true;
		} else {
			return false;
		}
	}

	// returns true if and only if both object are equal (same date)
	public boolean isEqual(Date other) {
		return ((other.day == this.day) && (other.month == this.month) && (other.year == this.year));
	}

	// returns true if and only if the date of the this object is before the date of the other object.
	public boolean isBefore(Date other) {
		if (other.year < this.year) {
			return false;
		} else if (other.year == this.year) {
			if (other.month < this.month) {
				return false;
			} else if (other.month == this.month) {
				if (other.day < this.day) {
					return false;
				} else if (other.day == this.day) {
					return false;
				} else {
					return true;
				}
			} else {
				return true;
			}
		} else {
			return true;
		}
	}

	// method which returns a new Date object with one day after the current day
	public Date nextDay() {
		Date newDate = new Date();

		// check all months with 31 days
		// check if the year is a leap year using leapYear() method
		// check all month with 31 days
		if ((this.month == 1) || (this.month == 3) || (this.month == 5) || (this.month == 7) || (this.month == 8)
				|| (this.month == 10) || (this.month == 12)) {
			if (this.day == 31) {
				// special case for 31.12.yyyy
				if (this.month == 12) {
					newDate.day = 1;
					newDate.month = 1;
					newDate.year = this.year + 1;
				} else {
					newDate.day = 1;
					newDate.month = this.month + 1;
					newDate.year = this.year;
				}
			} else {
				newDate.day = this.day + 1;
				newDate.month = this.month;
				newDate.year = this.year;
			}
		}
		// check all month with 30 days or less (February)
		else {
			// check February
			if (this.month == 2) {
				if (this.day == 28) {
					if (isLeapYear(this.year)) {
						newDate.day = 29;
						newDate.month = 2;
						newDate.year = this.year;
					} else {
						newDate.day = 1;
						newDate.month = 3;
						newDate.year = this.year;
					}
				} else {
					if (this.day == 29) {
						newDate.day = 1;
						newDate.month = 3;
						newDate.year = this.year;
					} else {
						newDate.day = this.day + 1;
						newDate.month = 2;
						newDate.year = this.year;
					}
				}
			} else {
				if (this.day == 30) {
					newDate.day = 1;
					newDate.month = this.month + 1;
					newDate.year = this.year;
				} else {
					newDate.day = this.day + 1;
					newDate.month = this.month;
					newDate.year = this.year;
				}
			}
		}
		return newDate;
	}
}
