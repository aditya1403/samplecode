// Import
import com.netfective.bluage.gapwalk.rt.provider.ScriptRegistry
import com.netfective.bluage.gapwalk.rt.call.MainProgramRunner
import com.netfective.bluage.gapwalk.io.support.FileConfigurationUtils
import com.netfective.bluage.gapwalk.rt.job.support.DefaultJobContext
import com.netfective.bluage.gapwalk.rt.utils.GroovyUtils
import com.netfective.bluage.gapwalk.rt.io.support.FileConfiguration
import com.netfective.bluage.gapwalk.rt.shared.AbendException
import com.netfective.bluage.gapwalk.rt.call.exception.GroovyExecutionException
// Variables
mpr = applicationContext.getBean("com.netfective.bluage.gapwalk.rt.call.ExecutionController", MainProgramRunner.class)
TreeMap mapTransfo = [:]
Map params = ["MapTransfo":mapTransfo]
// Execute job with utility functions
Binding binding = new Binding()
binding.setVariable("jobContext", jobContext)
def shell = new GroovyShell(binding).parse(ScriptRegistry.getScript("functions"))
//*********************************************************************
//*                             JOB                                   *
//*********************************************************************
shell.with {
	def jobName = "MAINETL"
	mpr.setJobContext(jobContext)
	displayStartJob(jobName)
	Map programResults = jobContext.getProgramResults().clone()
	def lastProgramResult
	//
	// STEP TO ALLOCATE OUTPUT DATASET ONLY
	//
	//
	// STEP TO EXECUTE MAINETL PROGRAM
	//
	lastProgramResult = stepRUNMAIN(shell, params, programResults)
	displayEndJob(jobName)
	return programResults.get("GroovyExecutionResult")
}
//*********************************************************************
//*                            STEPS                                  *
//*********************************************************************
// STEP RUNMAIN - PGM - MAINETL***************************************************
def stepRUNMAIN(Object shell, Map params, Map programResults){
	shell.with {
		if (checkValidProgramResults(programResults)) {
			return execStep("RUNMAIN", "MAINETL", programResults, {
				mpr
					.withFileConfigurations(new FileConfigurationUtils()
						.withJobContext(jobContext)
						.bluesam("STEPLIB")
						.dataset("TEST.USER.LOADLIB")
						.disposition("SHR")
						.build()
						.bluesam("INFILE")
						.dataset("EMPLOYEE")
						.disposition("SHR")
						.build()
						.bluesam("OUTFILE")
						.dataset("UPDATEDEMPLOYEE")
						.disposition("OLD")
						.build()
						.systemOut("SYSOUT")
						.output("*")
						.build()
						.fileSystem("SYSIN")
						.stream(
"""Notes ::
1. No creation or population of EMPLOYEE, it is assumed to already exist
2. Output file UPDATED_EMPLOYEE is allocated using IEFBR14 (this utility
3. STEPLIB: This is a special DD (Data Definition) statement that tells 
4. DSN=TEST.USER.LOADLIB: Specifies the dataset name that contains the c
5. Without STEPLIB, the system would only look in default system librari
\tSince MAINETL and CALCBENEFIT are user-defined and compiled into a cust""", getEncoding())
						.build()
						.getFileConfigurations())
					.withParameters(params)
					.runProgram("MAINETL")
				})
		}
	}
}
