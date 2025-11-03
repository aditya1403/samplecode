package com.company.app.mainetl.business.context;
import com.company.app.mainetl.business.model.Eof;
import com.company.app.mainetl.business.model.Infile;
import com.company.app.mainetl.business.model.Outfile;
import com.company.app.mainetl.business.model.WsBonus;
import com.company.app.mainetl.business.model.WsCallParam;
import com.company.app.mainetl.business.model.WsCallResult;
import com.company.app.mainetl.business.model.WsFlag;
import com.company.app.mainetl.business.model.WsTax;
import com.company.app.mainetl.business.model.WsText;
import com.company.app.mainetl.business.model.WsUpdatedSalary;
import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.io.metadata.builder.SequentialFileDescriptionBuilder;
import com.netfective.bluage.gapwalk.rt.io.SequentialFile;
import com.netfective.bluage.gapwalk.rt.jics.context.JicsRuntimeContext;
import com.netfective.bluage.gapwalk.rt.shared.ExecutionContext;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Data simplifier context MainetlContext.
 * 
 * <p>About 'onCode' field, <br>
 * </p>
 * 
 * <p>About 'onChar' field, <br>
 * </p>
 * 
 * <p>About 'infile' file, <br>uml entity: com.company.app.mainetl.business.model.Infile
 * <br></p>
 * 
 * <p>About 'outfile' file, <br>uml entity: com.company.app.mainetl.business.model.Outfile
 * <br></p>
 * 
 * <p>About 'wsUpdatedSalary' field, <br>uml entity: com.company.app.mainetl.business.model.WsUpdatedSalary
 * <br></p>
 * 
 * <p>About 'wsBonus' field, <br>uml entity: com.company.app.mainetl.business.model.WsBonus
 * <br></p>
 * 
 * <p>About 'wsTax' field, <br>uml entity: com.company.app.mainetl.business.model.WsTax
 * <br></p>
 * 
 * <p>About 'wsFlag' field, <br>uml entity: com.company.app.mainetl.business.model.WsFlag
 * <br></p>
 * 
 * <p>About 'wsText' field, <br>uml entity: com.company.app.mainetl.business.model.WsText
 * <br></p>
 * 
 * <p>About 'eof' field, <br>uml entity: com.company.app.mainetl.business.model.Eof
 * <br></p>
 * 
 * <p>About 'wsCallParam' field, <br>uml entity: com.company.app.mainetl.business.model.WsCallParam
 * <br></p>
 * 
 * <p>About 'wsCallResult' field, <br>uml entity: com.company.app.mainetl.business.model.WsCallResult
 * <br></p>
 * 
 */
@Component("com.company.app.mainetl.business.context.MainetlContext")
@Import({
	com.company.app.mainetl.business.model.Infile.class
,	com.company.app.mainetl.business.model.Outfile.class
})
@Lazy
@Scope("prototype")
public class MainetlContext extends JicsRuntimeContext {

	@Autowired
	private Infile infile;

	@Autowired
	private Outfile outfile;

	private SequentialFile infileFile;	

	private SequentialFile outfileFile;	
	
	private WsUpdatedSalary wsUpdatedSalary;
	private WsBonus wsBonus;
	private WsTax wsTax;
	private WsFlag wsFlag;
	private WsText wsText;
	private Eof eof;
	private WsCallParam wsCallParam;
	private WsCallResult wsCallResult;

	private List<RecordEntity> recordEntities;

	/**
	 * Default constructor.
	 * @param configuration the datasimplifier configuration
	 */
	public MainetlContext (@Qualifier("MainetlContextConfiguration") Configuration configuration) {
		super(configuration);
		initWorking(configuration);
		
		initRecordEntities();
	}
	
	

	/**
	 * Getter for the file infile.
	 * @return the infile
	 */
	public Infile getInfile() {
		return this.infile;
	}
	
	/**
	 * Getter for the file handler infileFile.
	 * @param executionContext the execution context
	 * @return the infileFile
	 */
	public SequentialFile getInfileHandler(ExecutionContext executionContext) {
		
		if(this.infileFile == null){
			this.infileFile = executionContext.getFileProvider().getFile(
				"EMPLOYEE.DAT",
				new SequentialFileDescriptionBuilder()
					.lineSequential()
					.build(),
				getConfiguration(), infile);
		}
		return this.infileFile;	
	}

	/**
	 * Getter for the file outfile.
	 * @return the outfile
	 */
	public Outfile getOutfile() {
		return this.outfile;
	}
	
	/**
	 * Getter for the file handler outfileFile.
	 * @param executionContext the execution context
	 * @return the outfileFile
	 */
	public SequentialFile getOutfileHandler(ExecutionContext executionContext) {
		
		if(this.outfileFile == null){
			this.outfileFile = executionContext.getFileProvider().getFile(
				"UPDATEDEMPLOYEE.DAT",
				new SequentialFileDescriptionBuilder()
					.lineSequential()
					.build(),
				getConfiguration(), outfile);
		}
		return this.outfileFile;	
	}

	/**
	 * Getter for wsUpdatedSalary.
	 * @return the wsUpdatedSalary
	 */
	public WsUpdatedSalary getWsUpdatedSalary() {
		return this.wsUpdatedSalary;
	}

	/**
	 * Setter for wsUpdatedSalary.
	 * @param reference the new value for wsUpdatedSalary
	 */
	public void setWsUpdatedSalary(RangeReference reference) {
		this.wsUpdatedSalary.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsBonus.
	 * @return the wsBonus
	 */
	public WsBonus getWsBonus() {
		return this.wsBonus;
	}

	/**
	 * Setter for wsBonus.
	 * @param reference the new value for wsBonus
	 */
	public void setWsBonus(RangeReference reference) {
		this.wsBonus.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsTax.
	 * @return the wsTax
	 */
	public WsTax getWsTax() {
		return this.wsTax;
	}

	/**
	 * Setter for wsTax.
	 * @param reference the new value for wsTax
	 */
	public void setWsTax(RangeReference reference) {
		this.wsTax.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsFlag.
	 * @return the wsFlag
	 */
	public WsFlag getWsFlag() {
		return this.wsFlag;
	}

	/**
	 * Setter for wsFlag.
	 * @param reference the new value for wsFlag
	 */
	public void setWsFlag(RangeReference reference) {
		this.wsFlag.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsText.
	 * @return the wsText
	 */
	public WsText getWsText() {
		return this.wsText;
	}

	/**
	 * Setter for wsText.
	 * @param reference the new value for wsText
	 */
	public void setWsText(RangeReference reference) {
		this.wsText.setBytes(reference.getBytes());
	}

	/**
	 * Getter for eof.
	 * @return the eof
	 */
	public Eof getEof() {
		return this.eof;
	}

	/**
	 * Setter for eof.
	 * @param reference the new value for eof
	 */
	public void setEof(RangeReference reference) {
		this.eof.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsCallParam.
	 * @return the wsCallParam
	 */
	public WsCallParam getWsCallParam() {
		return this.wsCallParam;
	}

	/**
	 * Setter for wsCallParam.
	 * @param reference the new value for wsCallParam
	 */
	public void setWsCallParam(RangeReference reference) {
		this.wsCallParam.setBytes(reference.getBytes());
	}

	/**
	 * Getter for wsCallResult.
	 * @return the wsCallResult
	 */
	public WsCallResult getWsCallResult() {
		return this.wsCallResult;
	}

	/**
	 * Setter for wsCallResult.
	 * @param reference the new value for wsCallResult
	 */
	public void setWsCallResult(RangeReference reference) {
		this.wsCallResult.setBytes(reference.getBytes());
	}

	@Override 
	public void cleanUp(){
		if(this.infileFile !=null && this.infileFile.isOpen() && !this.infileFile.isShared()) {
			this.infileFile.close();
		}
		if(this.infileFile !=null && !this.infileFile.isShared()){
			this.infileFile = null;
		}
		if(this.outfileFile !=null && this.outfileFile.isOpen() && !this.outfileFile.isShared()) {
			this.outfileFile.close();
		}
		if(this.outfileFile !=null && !this.outfileFile.isShared()){
			this.outfileFile = null;
		}
	}

	@Override
	protected void doReset() {
		cleanUp();
		this.infile.reset();
		this.outfile.reset();
	    // reset the working
		recordEntities.stream().forEach(e -> e.reset());
	}

	
	private void initWorking(Configuration configuration) {
		wsUpdatedSalary = new WsUpdatedSalary(configuration);
		wsBonus = new WsBonus(configuration);
		wsTax = new WsTax(configuration);
		wsFlag = new WsFlag(configuration);
		wsText = new WsText(configuration);
		eof = new Eof(configuration);
		wsCallParam = new WsCallParam(configuration);
		wsCallResult = new WsCallResult(configuration);
	}

	private void initRecordEntities() {
		recordEntities = Arrays.asList(wsUpdatedSalary, wsBonus, wsTax, wsFlag, wsText, eof, wsCallParam, wsCallResult);
	}

	@Override
	public String toString(){
		StringBuilder toSB = new StringBuilder("\nMainetlContext:\n");
		if(!this.recordEntities.isEmpty()){
			this.recordEntities.forEach(e -> toSB.append(e.getClass().getSimpleName()).append(" : [").append(e.toString()).append("]\n"));
		}
		return toSB.toString();
	}

}
