package it.unipd.dei.webapp.students_webapp.resource;

public class Valutazione {
	private long srcid;
	private long tgtid;
	private String explanation;
	private short score;
	
	public long getSrcid() {
		return srcid;
	}
	
	public void setSrcid(long srcid) {
		this.srcid = srcid;
	}
	
	public long getTgtid() {
		return tgtid;
	}
	
	public void setTgtid(long tgtid) {
		this.tgtid = tgtid;
	}
	
	public String getExplanation() {
		return explanation;
	}
	
	public void setExplanation(String explanation) {
		this.explanation = explanation;
	}
	
	public short getScore() {
		return score;
	}
	
	public void setScore(short score) {
		this.score = score;
	}

	@Override
	public String toString() {
		return "Valutazione [srcid=" + srcid + ", tgtid=" + tgtid + ", explanation=" + explanation + ", score=" + score
				+ "]";
	}
	
}
