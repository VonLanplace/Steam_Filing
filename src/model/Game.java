package model;

public class Game {
	// gamename,year,month,avg,gain,peak,avg_peak_perc
	private String gamename;
	private int year;
	private String month;
	private Double avg;
	private Double gain;
	private int peak;
	private Double avgPeakPerc;

	public Game() {
		super();
	}

	public Game(String line) {
		// TODO Auto-generated constructor stub
		super();
		String[] boxes = line.split(",");
		this.gamename = boxes[0];
		this.year = Integer.parseInt(boxes[1]);
		this.month = boxes[2];
		this.avg = Double.parseDouble(boxes[3]);
		try {
			this.gain = Double.parseDouble(boxes[4]);
		} catch (NumberFormatException e) {
			this.gain = 0.0;
		}
		this.peak = Integer.parseInt(boxes[5]);
		this.avgPeakPerc = Double.parseDouble(boxes[6].replace("%", ""));
	}

	@Override
	public String toString() {
		return "Game [gamename=" + gamename + ", year=" + year + ", month=" + month + ", avg=" + avg + ", gain=" + gain
				+ ", peak=" + peak + ", avgPeakPerc=" + avgPeakPerc + "%]";
	}

	public String getGamename() {
		return gamename;
	}

	public void setGamename(String gamename) {
		this.gamename = gamename;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public Double getAvg() {
		return avg;
	}

	public void setAvg(Double avg) {
		this.avg = avg;
	}

	public Double getGain() {
		return gain;
	}

	public void setGain(Double gain) {
		this.gain = gain;
	}

	public int getPeak() {
		return peak;
	}

	public void setPeak(int peak) {
		this.peak = peak;
	}

	public Double getAvgPeakPerc() {
		return avgPeakPerc;
	}

	public void setAvgPeakPerc(Double avgPeakPerc) {
		this.avgPeakPerc = avgPeakPerc;
	}
}
